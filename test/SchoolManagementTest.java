import Exceptions.ModuleAlreadyExistsException;
import Exceptions.ModuleNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Stream;
import schoolmanagement.*;
import schoolmanagement.Module;

/**
 * Tests for the domain layer. Exit code 0 if everything passes. All reads and writes go to a
 * temporary directory (-Dschool.data.dir, set here), never to the real data files.
 */
public class SchoolManagementTest {
    private static final String[] DATA_FILES = {
        "admins.txt", "teachers.txt", "students.txt", "Module.txt", "enrollment.txt", "assessment.txt"
    };
    private static final PrintStream console = System.out;
    private static Path dataDir;
    private static Map<String, byte[]> realData;
    private static int passed;
    private static int failed;

    private interface Case {
        void run() throws Exception;
    }

    public static void main(String[] args) throws Exception {
        dataDir = Files.createTempDirectory("school-test");
        System.setProperty("school.data.dir", dataDir.toString());
        realData = readRealData();
        System.setOut(new PrintStream(OutputStream.nullOutputStream()));  // the domain classes log to stdout
        try {
            test("accounts are validated and unique", SchoolManagementTest::accounts);
            test("modules are validated", SchoolManagementTest::modules);
            test("assessment rules", SchoolManagementTest::assessments);
            test("enrollment rules", SchoolManagementTest::enrollments);
            test("changing module clears marks", SchoolManagementTest::changingModule);
            test("mark bounds", SchoolManagementTest::markBounds);
            test("persistence round trip", SchoolManagementTest::roundTrip);
            test("unreadable files are kept", SchoolManagementTest::corruptFiles);
            test("email changes carry records along", SchoolManagementTest::emailChanges);
            test("admin adds, updates and removes modules", SchoolManagementTest::adminModules);
            test("GPA and transcript", SchoolManagementTest::transcript);
            test("search and filters", SchoolManagementTest::search);
            test("grade analytics", SchoolManagementTest::analytics);
            test("existing data files still load", SchoolManagementTest::existingData);
            test("UITheme installs cleanly", SchoolManagementTest::uiThemeInstalls);
            test("real data files untouched", SchoolManagementTest::realDataUntouched);
        } finally {
            System.setOut(console);
            clear(dataDir);
            Files.delete(dataDir);
        }
        console.println(passed + " passed, " + failed + " failed");
        System.exit(failed == 0 ? 0 : 1);
    }

    // ---- tests ----

    private static void accounts() {
        Student s = student("Sam", "sam@uni.edu");
        check(s.login("SAM@uni.edu ", "secret1"), "login ignores email case and spaces");
        check(!s.login("sam@uni.edu", "wrong"), "wrong password refused");
        check(!s.login(null, null), "null login refused");
        check(!Student.createAccount(s), "same account twice");
        check(!Student.createAccount(null), "null account");
        student("Other", "Sam@Uni.edu");
        student("Bad", "not-an-email");
        student("Null", null);
        equal(1, Student.getAllStudents().size(), "duplicate, invalid and null emails are not registered");
        check(!Person.isValidEmail("a b@c"), "email with a space");

        teacher("Ada", "ada@uni.edu");
        teacher("Copy", "ADA@uni.edu");
        equal(1, Teacher.getAllTeachers().size(), "duplicate teacher");

        admin();
        admin();
        equal(1, Admin.getAllAdmins().size(), "duplicate admin");
    }

    private static void modules() {
        Teacher t = teacher("Ada", "ada@uni.edu");
        Module m = module("CS1", t, 3, 2);
        check(Module.findByCode(" cs1 ") == m, "lookup ignores case and spaces");
        check(Module.findByCode(null) == null && Module.findByCode("nope") == null, "missing module");
        rejects(() -> new Module("cs1", "Again", t, 3, 2), "duplicate code");
        rejects(() -> new Module(" ", "x", t, 3, 2), "blank code");
        rejects(() -> new Module("CS2", "", t, 3, 2), "blank name");
        rejects(() -> new Module("CS2", "x", null, 3, 2), "missing teacher");
        rejects(() -> new Module("CS2", "x", t, 0, 2), "zero credits");
        rejects(() -> new Module("CS2", "x", t, 3, 0), "zero capacity");
        rejects(() -> new Module("CS2", "x", t, 3, 2, new String[0]), "no time slot");
        equal(1, Module.getAllModules().size(), "rejected modules are not registered");
        equal("", m.getDepartment(), "default department");
    }

    private static void assessments() {
        Module m = module("CS1", teacher("Ada", "ada@uni.edu"), 3, 5);
        check(m.addAssessment(assessment("Midterm", 40)), "first assessment");
        check(!m.addAssessment(assessment("MIDTERM", 10)), "duplicate name");
        check(!m.addAssessment(assessment("Final", 61)), "total above 100");
        check(m.addAssessment(assessment("Final", 60)), "total of exactly 100");
        check(!m.addAssessment(assessment("Extra", 1)), "nothing fits after 100");
        check(!m.addAssessment(null), "null assessment");
        rejects(() -> assessment(" ", 10), "blank name");
        rejects(() -> assessment("x", -1), "negative maximum");
        rejects(() -> assessment("x", 101), "maximum above 100");
    }

    private static void enrollments() {
        Teacher t = teacher("Ada", "ada@uni.edu");
        Module small = module("CS1", t, 3, 1);
        Student a = student("A", "a@uni.edu");
        Student b = student("B", "b@uni.edu");

        Enrollment e = new Enrollment(a, small, "9-11");
        rejects(() -> new Enrollment(a, small, "9-11"), "duplicate enrollment");
        rejects(() -> new Enrollment(b, small, "9-11"), "over capacity");
        rejects(() -> new Enrollment(b, null, "9-11"), "missing module");
        check(!b.enrollInModule(small, "9-11"), "enrollInModule reports a refusal");

        b.cancelEnrollment(e);
        equal(1, Enrollment.getAllEnrollments().size(), "cannot cancel another student's enrollment");
        a.cancelEnrollment(e);
        equal(0, Enrollment.getAllEnrollments().size(), "cancelling the last enrollment sticks");
        reload();
        equal(0, Enrollment.getAllEnrollments().size(), "and is saved");

        Module second = module("CS2", t, 3, 5);
        rejects(() -> new Enrollment(b, second, "3-5"), "time slot not offered");
        new Enrollment(b, second, "1-3");
        for (int i = 3; i <= 7; i++) {
            new Enrollment(b, module("CS" + i, t, 3, 5), "9-11");
        }
        Module seventh = module("CS8", t, 3, 5);
        rejects(() -> new Enrollment(b, seventh, "9-11"), "seventh module");
    }

    private static void changingModule() {
        Teacher t = teacher("Ada", "ada@uni.edu");
        Module one = examModule("CS1", t, 3);
        Module two = module("CS2", t, 3, 5);
        Enrollment e = new Enrollment(student("Sam", "sam@uni.edu"), one, "9-11");
        check(e.setMarks(assessment("Exam", 100), 70), "mark accepted");

        e.changeModule(one, "1-3");
        equal(1, e.getMarks().size(), "a new time slot keeps the marks");
        e.changeModule(two, "9-11");
        equal(0, e.getMarks().size(), "a new module discards them");
        equal("CS2", e.getModule().getModuleCode(), "module changed");
        rejects(() -> e.changeModule(two, "nope"), "time slot not offered");
        rejects(() -> e.changeModule(null, "9-11"), "missing module");
    }

    private static void markBounds() {
        Module m = module("CS1", teacher("Ada", "ada@uni.edu"), 3, 5);
        Assessment mid = assessment("Mid", 50);
        Assessment last = assessment("Final", 50);
        m.addAssessment(mid);
        m.addAssessment(last);
        Enrollment e = new Enrollment(student("Sam", "sam@uni.edu"), m, "9-11");

        check(!e.setMarks(mid, -1), "negative mark");
        check(!e.setMarks(mid, 50.5), "mark above the maximum");
        check(!e.setMarks(mid, Double.NaN), "NaN");
        check(!e.setMarks(mid, Double.POSITIVE_INFINITY), "infinity");
        check(!e.setMarks(assessment("Other", 10), 5), "assessment from elsewhere");
        check(e.setMarks(mid, 0), "zero");
        check(e.setMarks(mid, 40), "marks can be corrected");
        near(40, e.getMarks().get(mid), "corrected mark");
        check(Double.isNaN(e.getPercentage()), "no score until everything is marked");
        check(e.setMarks(last, 50), "full marks");
        near(90, e.getPercentage(), "score");
    }

    private static void roundTrip() throws IOException {
        Teacher t = teacher("Ada", "ada@uni.edu");
        t.setQualification("PhD");
        Teacher.saveTeachersToFile();
        Student s = student("Sam", "sam@uni.edu");
        s.setGuardContact("01111111111");
        Module m = examModule("CS1", t, 3);
        m.setDepartment(" Computing ");
        Module.saveModulesToFile();
        Enrollment e = new Enrollment(s, m, "11-1");
        e.setMarks(assessment("Exam", 100), 88.5);
        e.calculateFinalGrade();
        Enrollment.saveEnrollmentsToFile();
        admin().setSalary(1000);
        Admin.saveAdminsToFile();
        Assessment.assessmentList.add(assessment("Quiz", 10));
        Assessment.saveAssessmentsToFile();

        Assessment.assessmentList.clear();
        reload();
        Assessment.readAssessmentsFromFile();

        equal("PhD", Teacher.findByEmail("ada@uni.edu").getQualification(), "teacher");
        equal("01111111111", Student.findByEmail("sam@uni.edu").getGuardContact(), "student");
        near(1000, Admin.getAllAdmins().get(0).getSalary(), "admin");
        Module loaded = Module.findByCode("CS1");
        equal("Computing", loaded.getDepartment(), "department");
        equal(1, loaded.getAllAssessments().size(), "module assessments");
        Enrollment back = Enrollment.getAllEnrollments().get(0);
        check(back.getModule() == loaded, "enrollment resolves to the current module");
        check(back.getStudent() == Student.findByEmail("sam@uni.edu"), "and to the current student");
        equal("11-1", back.getTimeSlot(), "time slot");
        near(88.5, back.getPercentage(), "marks");
        near(88.5, back.getFinalGrade(), "final grade");
        equal(1, Assessment.assessmentList.size(), "assessment file");
        equal(0, filesEndingWith(".tmp"), "no temporary files left behind");
    }

    private static void corruptFiles() throws IOException {
        Files.writeString(dataDir.resolve("students.txt"), "not a serialized list");
        Student.loadStudentsFromFile();
        equal(0, Student.getAllStudents().size(), "unreadable file gives an empty list");
        equal(1, filesEndingWith(".corrupt"), "and is copied aside");

        Files.write(dataDir.resolve("Module.txt"), new byte[0]);
        Module.loadModulesFromFile();
        equal(0, Module.getAllModules().size(), "empty file gives an empty list");
        equal(1, filesEndingWith(".corrupt"), "an empty file is not corrupt");
    }

    private static void emailChanges() {
        Teacher t = teacher("Ada", "ada@uni.edu");
        Student s = student("Sam", "sam@uni.edu");
        student("Kim", "kim@uni.edu");
        new Enrollment(s, module("CS1", t, 3, 5), "9-11");

        check(!s.changeEmail("KIM@uni.edu"), "email in use");
        check(!s.changeEmail("bad"), "invalid email");
        check(!s.changeEmail(null), "null email");
        check(s.changeEmail("sam2@uni.edu"), "student email changed");
        check(t.changeEmail("ada2@uni.edu"), "teacher email changed");
        reload();
        equal(1, Student.findByEmail("sam2@uni.edu").getEnrollmentCount(), "enrollments follow the student");
        equal("ada2@uni.edu", Module.findByCode("CS1").getModuleTeacher().getEmail(), "modules follow the teacher");
    }

    private static void adminModules() throws Exception {
        Admin admin = admin();
        Teacher t = teacher("Ada", "ada@uni.edu");
        String[] morning = {"9-11"};
        admin.addModule("CS1", "Intro", t, 3, 2, morning);
        try {
            admin.addModule("cs1", "Again", t, 3, 2, morning);
            throw new AssertionError("duplicate module added");
        } catch (ModuleAlreadyExistsException expected) {
        }
        equal(1, Module.getAllModules().size(), "one module");

        Module m = Module.findByCode("CS1");
        m.addAssessment(assessment("Exam", 100));
        m.setDepartment("Computing");
        new Enrollment(student("A", "a@uni.edu"), m, "9-11");
        new Enrollment(student("B", "b@uni.edu"), m, "9-11");
        try {
            admin.updateModule("CS1", "Intro", t, 1, morning);
            throw new AssertionError("capacity below enrollment accepted");
        } catch (IllegalArgumentException expected) {
        }
        admin.updateModule("CS1", "Intro II", t, 3, new String[] {"1-3"});
        reload();
        m = Module.findByCode("CS1");
        equal("Intro II", m.getModuleName(), "name updated");
        equal(3, m.getMaxCapacity(), "capacity updated");
        equal("Computing", m.getDepartment(), "department kept");
        equal(1, m.getAllAssessments().size(), "assessments kept");

        try {
            admin.updateModule("NOPE", "x", t, 3, morning);
            throw new AssertionError("updated a missing module");
        } catch (ModuleNotFoundException expected) {
        }
        Admin.removeModule(m);
        reload();
        check(Module.findByCode("CS1") == null, "module removed");
        equal(0, Enrollment.getAllEnrollments().size(), "its enrollments removed");
    }

    private static void transcript() throws IOException {
        Teacher t = teacher("Ada", "ada@uni.edu");
        Student s = student("Sam, Jr.", "sam@uni.edu");
        Enrollment first = new Enrollment(s, examModule("A1", t, 4), "9-11");
        Enrollment second = new Enrollment(s, examModule("B1", t, 2), "9-11");
        new Enrollment(s, examModule("C1", t, 3), "9-11");
        first.setMarks(assessment("Exam", 100), 95);
        second.setMarks(assessment("Exam", 100), 65);

        Transcript result = Transcript.of(s);
        equal(3, result.lines().size(), "every module listed");
        near(3.0, result.weightedGpa(), "weighted GPA: (4*4 + 1*2) / 6");
        near(2.5, result.averageGpa(), "average GPA: (4 + 1) / 2");
        equal("N/A", result.lines().get(2).letter(), "unmarked module is not an F");
        equal("{A=1, B=0, C=0, D=1, F=0}", result.gradeDistribution().toString(), "distribution");

        Map<Double, String> boundaries = new LinkedHashMap<>();
        boundaries.put(90.0, "A");
        boundaries.put(89.99, "B");
        boundaries.put(80.0, "B");
        boundaries.put(70.0, "C");
        boundaries.put(60.0, "D");
        boundaries.put(59.99, "F");
        boundaries.put(0.0, "F");
        boundaries.forEach((score, letter) -> equal(letter, Transcript.letterGrade(score), "grade for " + score));

        Path text = dataDir.resolve("transcript.txt");
        result.export(text);
        String report = Files.readString(text);
        check(report.contains("Weighted GPA: 3.00") && report.contains("Average GPA: 2.50"), "text export");

        Path csv = dataDir.resolve("transcript.CSV");
        result.export(csv);
        List<String> rows = Files.readAllLines(csv);
        equal(4, rows.size(), "header and one row per module");
        equal("\"Sam, Jr.\",sam@uni.edu,A1,Module A1,4,95.00,A", rows.get(1), "CSV row with a quoted name");

        Student formula = student("=1+1", "f@uni.edu");
        check(Double.isNaN(Transcript.of(formula).weightedGpa()), "no modules, no GPA");
        new Enrollment(formula, Module.findByCode("A1"), "9-11");
        check(Transcript.of(formula).toCsv().contains("'=1+1"), "spreadsheet formulas are neutralised");
    }

    private static void search() {
        Teacher ada = teacher("Ada Lovelace", "ada@uni.edu");
        Teacher alan = teacher("Alan Turing", "alan@uni.edu");
        Module programming = new Module("CS101", "Programming", ada, 3, 1);
        programming.setDepartment("Computing");
        new Module("MA201", "Algebra", alan, 3, 5).setDepartment("Mathematics");
        Student sam = student("Sam Hill", "sam@uni.edu");
        student("Kim Lee", "kim@uni.edu");
        new Enrollment(sam, programming, "9-11");

        SearchService.Availability any = SearchService.Availability.ANY;
        equal(List.of("CS101"), codes("cs1", any), "by code");
        equal(List.of("MA201"), codes("ALGE", any), "by name");
        equal(List.of("MA201"), codes("turing", any), "by teacher");
        equal(List.of("CS101"), codes("comput", any), "by department");
        equal(List.of("CS101", "MA201"), codes(null, any), "no query");
        equal(List.of(), codes("zzz", any), "no match");
        equal(List.of("MA201"), codes("", SearchService.Availability.OPEN), "open seats");
        equal(List.of("CS101"), codes("", SearchService.Availability.FULL), "full");

        SearchService.EnrollmentStatus all = SearchService.EnrollmentStatus.ANY;
        equal(List.of("Sam Hill"), names("hill", all), "by name");
        equal(List.of("Kim Lee"), names("KIM@", all), "by email");
        equal(List.of("Sam Hill"), names("programming", all), "by module");
        equal(List.of("Sam Hill"), names("", SearchService.EnrollmentStatus.ENROLLED), "enrolled");
        equal(List.of("Kim Lee"), names("", SearchService.EnrollmentStatus.NOT_ENROLLED), "not enrolled");
        equal(List.of(), names("kim", SearchService.EnrollmentStatus.ENROLLED), "query and filter");
    }

    private static void analytics() throws IOException {
        Teacher t = teacher("Ada", "ada@uni.edu");
        Module m = module("CS1", t, 3, 10);
        Assessment mid = assessment("Mid", 40);
        Assessment last = assessment("Final", 60);
        m.addAssessment(mid);
        m.addAssessment(last);

        GradeAnalytics.ModuleStats none = GradeAnalytics.statsFor(m);
        check(none.graded() == 0 && Double.isNaN(none.mean()) && Double.isNaN(none.passRate()), "nobody graded");
        check(none.summary().contains("Mean: N/A"), "summary without grades");

        double[][] marks = {{40, 60}, {30, 45}, {20, 30}, {24, 36}};
        for (int i = 0; i < marks.length; i++) {
            Enrollment e = new Enrollment(student("S" + (i + 1), "s" + (i + 1) + "@uni.edu"), m, "9-11");
            e.setMarks(mid, marks[i][0]);
            e.setMarks(last, marks[i][1]);
        }
        Enrollment unfinished = new Enrollment(student("S5", "s5@uni.edu"), m, "9-11");
        unfinished.setMarks(mid, 10);

        GradeAnalytics.ModuleStats stats = GradeAnalytics.statsFor(m);
        equal(5, stats.enrolled(), "enrolled");
        equal(4, stats.graded(), "graded");
        near(71.25, stats.mean(), "mean");
        near(67.5, stats.median(), "median of an even count");
        near(50, stats.min(), "min");
        near(100, stats.max(), "max");
        near(75, stats.passRate(), "pass rate");

        Path csv = dataDir.resolve("grades.csv");
        GradeAnalytics.exportCsv(m, csv);
        List<String> rows = Files.readAllLines(csv);
        equal(6, rows.size(), "header and one row per student");
        equal("Student,Email,Time slot,Mid (max 40),Final (max 60),Score,Grade", rows.get(0), "header");
        equal("S1,s1@uni.edu,9-11,40.0,60.0,100.00,A", rows.get(1), "graded row");
        equal("S5,s5@uni.edu,9-11,10.0,,N/A,N/A", rows.get(5), "unfinished row");

        unfinished.setMarks(last, 0);
        stats = GradeAnalytics.statsFor(m);
        near(60, stats.median(), "median of an odd count");
        near(60, stats.passRate(), "pass rate counts a score of exactly 60");
    }

    private static void existingData() throws IOException {
        if (realData.isEmpty()) {
            console.println("      (no data files in the working directory; nothing to check)");
            return;
        }
        for (Map.Entry<String, byte[]> file : realData.entrySet()) {
            Files.write(dataDir.resolve(file.getKey()), file.getValue());
        }
        reload();
        Assessment.readAssessmentsFromFile();
        equal(0, filesEndingWith(".corrupt"), "data files written before these changes are readable");
        for (Enrollment e : Enrollment.getAllEnrollments()) {
            check(e.getStudent() != null && e.getModule() != null, "enrollment is complete");
            e.getPercentage();
        }
    }

    private static void uiThemeInstalls() {
        GUI.UITheme.install();
        check(javax.swing.UIManager.getLookAndFeel() != null, "look and feel installed");
        equal(28, javax.swing.UIManager.getInt("Table.rowHeight"), "table row height default");
        javax.swing.JPanel panel = new javax.swing.JPanel();
        javax.swing.JButton primary = new javax.swing.JButton("Save");
        javax.swing.JButton secondary = new javax.swing.JButton("Cancel");
        javax.swing.JButton danger = new javax.swing.JButton("Delete");
        javax.swing.JTable table = new javax.swing.JTable(new Object[][] {{"CS1", 95.0}}, new String[] {"Code", "Score"});
        panel.add(primary);
        panel.add(secondary);
        panel.add(danger);
        panel.add(new javax.swing.JScrollPane(table));
        GUI.UITheme.stylePrimaryButton(primary);
        GUI.UITheme.styleSecondaryButton(secondary);
        GUI.UITheme.styleDangerButton(danger);
        GUI.UITheme.styleTable(table);
        GUI.UITheme.applyTheme(panel);
        equal(28, table.getRowHeight(), "styled table row height");
        check(!table.getTableHeader().getReorderingAllowed(), "table header reordering disabled");
        equal(GUI.UITheme.INDIGO, primary.getBackground(), "primary button accent");
        equal(GUI.UITheme.DANGER, danger.getBackground(), "danger button accent");
    }

    private static void realDataUntouched() throws IOException {
        Map<String, byte[]> now = readRealData();
        equal(realData.keySet(), now.keySet(), "data files");
        for (String name : now.keySet()) {
            check(Arrays.equals(realData.get(name), now.get(name)), name + " was modified");
        }
    }

    // ---- fixtures ----

    private static Student student(String name, String email) {
        return new Student(name, 20, "01000000000", email, "Giza", "secret1");
    }

    private static Teacher teacher(String name, String email) {
        Teacher t = new Teacher(name, 40, "01000000000", email, "Cairo", "secret1");
        Teacher.saveTeachersToFile();
        return t;
    }

    private static Admin admin() {
        Admin a = new Admin("Root", 30, "01000000000", "admin@uni.edu", "Cairo", "secret1");
        Admin.saveAdminsToFile();
        return a;
    }

    private static Module module(String code, Teacher teacher, int credits, int capacity) {
        Module m = new Module(code, "Module " + code, teacher, credits, capacity);
        Module.saveModulesToFile();
        return m;
    }

    /** A module assessed by a single exam out of 100. */
    private static Module examModule(String code, Teacher teacher, int credits) {
        Module m = module(code, teacher, credits, 5);
        m.addAssessment(assessment("Exam", 100));
        Module.saveModulesToFile();
        return m;
    }

    private static Assessment assessment(String name, int max) {
        return new Assessment(name, "Exam", max);
    }

    private static List<String> codes(String query, SearchService.Availability availability) {
        return SearchService.searchModules(query, availability).stream().map(Module::getModuleCode).toList();
    }

    private static List<String> names(String query, SearchService.EnrollmentStatus status) {
        return SearchService.searchStudents(query, status).stream().map(Student::getName).toList();
    }

    // ---- harness ----

    private static void test(String name, Case body) {
        try {
            clear(dataDir);
            reload();
            Assessment.assessmentList.clear();
            body.run();
            passed++;
            console.println("PASS  " + name);
        } catch (Throwable t) {
            failed++;
            console.println("FAIL  " + name + ": " + t);
            t.printStackTrace(console);
        }
    }

    private static void reload() {
        Admin.loadAdminsFromFile();
        Teacher.loadTeachersFromFile();
        Student.loadStudentsFromFile();
        Module.loadModulesFromFile();
        Enrollment.loadEnrollmentsFromFile();
    }

    private static Map<String, byte[]> readRealData() throws IOException {
        Map<String, byte[]> contents = new LinkedHashMap<>();
        for (String name : DATA_FILES) {
            Path file = Path.of(name);
            if (Files.exists(file)) {
                contents.put(name, Files.readAllBytes(file));
            }
        }
        return contents;
    }

    private static int filesEndingWith(String suffix) throws IOException {
        try (Stream<Path> files = Files.list(dataDir)) {
            return (int) files.filter(f -> f.toString().endsWith(suffix)).count();
        }
    }

    private static void clear(Path directory) throws IOException {
        try (Stream<Path> files = Files.list(directory)) {
            for (Path file : files.toList()) {
                Files.delete(file);
            }
        }
    }

    private static void check(boolean condition, String what) {
        if (!condition) {
            throw new AssertionError(what);
        }
    }

    private static void equal(Object expected, Object actual, String what) {
        if (!Objects.equals(expected, actual)) {
            throw new AssertionError(what + ": expected " + expected + " but was " + actual);
        }
    }

    private static void near(double expected, double actual, String what) {
        if (!(Math.abs(expected - actual) < 1e-6)) {
            throw new AssertionError(what + ": expected " + expected + " but was " + actual);
        }
    }

    private static void rejects(Runnable action, String what) {
        try {
            action.run();
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError(what + " was accepted");
    }
}
