package schoolmanagement;
import java.util.*;
import java.io.*;

public class Enrollment implements Serializable {
    public static final int MAX_MODULES_PER_STUDENT = 6;

    // student and module are saved copies; the getters resolve them to the current records.
    private Student student;
    private Module module;
    private String timeSlot;
    private HashMap<Assessment, Double> marks;
    private float finalGrade;
    private static ArrayList<Enrollment> enrollments = new ArrayList<>();
    private static boolean loaded;
    private static final String filename = "enrollment.txt";
    private static final long serialVersionUID = 1L;  // Added for serialization

    /** Creates, registers and saves the enrollment; throws IllegalArgumentException if it is not allowed. */
    public Enrollment(Student student, Module module, String timeSlot) {
        String problem = problemWith(student, module, timeSlot);
        if (problem != null) {
            throw new IllegalArgumentException(problem);
        }
        this.student = student;
        this.module = module;
        this.timeSlot = timeSlot;
        this.marks = new HashMap<>();
        getAllEnrollments().add(this);
        saveEnrollmentsToFile();
    }

    /** Why this enrollment is not allowed, or null if it is. */
    public static String problemWith(Student student, Module module, String timeSlot) {
        if (student == null || module == null) {
            return "A student and a module are required.";
        }
        int count = 0;
        for (Enrollment e : getAllEnrollments()) {
            if (student.hasEmail(e.student.getEmail())) {
                if (e.module.getModuleCode().equals(module.getModuleCode())) {
                    return "Already enrolled in this module.";
                }
                count++;
            }
        }
        if (count >= MAX_MODULES_PER_STUDENT) {
            return "A student cannot enroll in more than " + MAX_MODULES_PER_STUDENT + " modules.";
        }
        if (!offers(module, timeSlot)) {
            return module.getModuleCode() + " is not offered at " + timeSlot + ".";
        }
        if (numberofStudents(module) >= module.getMaxCapacity()) {
            return module.getModuleCode() + " is full.";
        }
        return null;
    }

    private static boolean offers(Module module, String timeSlot) {
        return Arrays.asList(module.getTimeSlots()).contains(timeSlot);
    }

    /** Changes the time slot and/or module. Marks belong to a module, so switching discards them. */
    public void changeModule(Module newModule, String newTimeSlot) {
        if (newModule == null || !offers(newModule, newTimeSlot)) {
            throw new IllegalArgumentException("That module is not offered at " + newTimeSlot + ".");
        }
        if (!newModule.getModuleCode().equals(module.getModuleCode())) {
            // Same rules as a new enrollment, except that the student's module count does not change.
            for (Enrollment e : getAllEnrollments()) {
                if (e != this && e.student.getEmail().equals(student.getEmail())
                        && e.module.getModuleCode().equals(newModule.getModuleCode())) {
                    throw new IllegalArgumentException("Already enrolled in this module.");
                }
            }
            if (numberofStudents(newModule) >= newModule.getMaxCapacity()) {
                throw new IllegalArgumentException(newModule.getModuleCode() + " is full.");
            }
            getMarks().clear();
            finalGrade = 0;
        }
        module = newModule;
        timeSlot = newTimeSlot;
        saveEnrollmentsToFile();
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    /** Records a mark; returns false unless it is between 0 and the assessment's maximum. */
    public boolean setMarks(Assessment assessment, double mark) {
        ArrayList<Assessment> offered = getModule().getAllAssessments();
        int index = offered.indexOf(assessment);
        // Written this way round so that NaN is rejected too.
        if (index < 0 || !(mark >= 0 && mark <= offered.get(index).getGradeMax())) {
            return false;
        }
        getMarks().put(offered.get(index), mark);
        return true;
    }

    public Student getStudent() {
        Student current = Student.findByEmail(student.getEmail());
        return current != null ? current : student;
    }

    public Module getModule() {
        Module current = Module.findByCode(module.getModuleCode());
        return current != null ? current : module;
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    public HashMap<Assessment, Double> getMarks() {
        if (marks == null) {
            marks = new HashMap<>();
        }
        return marks;
    }

    public static ArrayList<Enrollment> getAllEnrollments() {
        // A flag rather than isEmpty(): an emptied list must not be re-read from disk.
        if (!loaded) {
            loadEnrollmentsFromFile();
        }
        return enrollments;
    }

    public float calculateFinalGrade() {
        if (marks == null || marks.isEmpty()) return 0;

        double total = 0;
        for (double mark : marks.values()) {
            total += mark;
        }
        finalGrade = (float)total;
        return finalGrade;
    }

    public float getFinalGrade() {
        return finalGrade;
    }

    /** Score out of 100 to two decimals, or NaN until every assessment of the module is marked. */
    public double getPercentage() {
        double earned = 0;
        int max = 0;
        for (Assessment a : getModule().getAllAssessments()) {
            Double mark = getMarks().get(a);
            if (mark == null) {
                return Double.NaN;
            }
            earned += mark;
            max += a.getGradeMax();
        }
        return max == 0 ? Double.NaN : Math.round(earned * 10000 / max) / 100.0;
    }

    public void displayMarks() {
        if (marks == null || marks.isEmpty()) {
            System.out.println("No marks recorded yet.");
            return;
        }

        System.out.println("Marks for " + getStudent().getName() + " in " + getModule().getModuleName() + ":");
        for (Map.Entry<Assessment, Double> entry : marks.entrySet()) {
            System.out.println(entry.getKey().getAssessmentName() + ": " + entry.getValue());
        }
    }

    public static ArrayList<Student> getStudentsInTimeSlot(Module module, String timeSlot) {
        ArrayList<Student> students = new ArrayList<>();
        for (Enrollment e : getAllEnrollments()) {
            if (e.module.getModuleCode().equals(module.getModuleCode()) && e.getTimeSlot().equals(timeSlot)) {
                students.add(e.getStudent());
            }
        }
        return students;
    }

    public static boolean enrollStudentInTimeSlot(Student student, Module module, String timeSlot) {
        String problem = problemWith(student, module, timeSlot);
        if (problem != null) {
            System.out.println("Error: " + problem);
            return false;
        }
        new Enrollment(student, module, timeSlot);
        System.out.println("Student enrolled successfully in time slot: " + timeSlot);
        return true;
    }

    public void editEnrollment(String newTimeSlot) {
        changeModule(getModule(), newTimeSlot);
        System.out.println("Enrollment updated: New timeslot is " + newTimeSlot);
    }

    public static int numberofStudents(Module m) {
        int counter = 0;
        for (Enrollment e : getAllEnrollments()) {
            if (e.module.getModuleCode().equals(m.getModuleCode())) {
                counter++;
            }
        }
        return counter;
    }

    static void removeModuleEnrollments(String moduleCode) {
        if (getAllEnrollments().removeIf(e -> e.module.getModuleCode().equals(moduleCode))) {
            saveEnrollmentsToFile();
        }
    }

    public static void saveEnrollmentsToFile() {
        DataStore.save(filename, getAllEnrollments());
    }

    public static void loadEnrollmentsFromFile() {
        enrollments = DataStore.loadList(filename);
        loaded = true;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Enrollment other = (Enrollment) obj;
        return this.student.getEmail().equals(other.student.getEmail()) &&
               this.module.getModuleCode().equals(other.module.getModuleCode());
    }

    @Override
    public int hashCode() {
        return Objects.hash(student.getEmail(), module.getModuleCode());
    }
}
