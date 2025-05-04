package schoolmanagement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** Case-insensitive substring search over modules and students. A blank query matches everything. */
public final class SearchService {
    public enum Availability { ANY, OPEN, FULL }

    public enum EnrollmentStatus { ANY, ENROLLED, NOT_ENROLLED }

    private SearchService() {}

    /** Matches on code, name, department, or the teacher's name or email. */
    public static List<Module> searchModules(String query, Availability availability) {
        String wanted = normalize(query);
        List<Module> found = new ArrayList<>();
        for (Module m : Module.getAllModules()) {
            boolean full = Enrollment.numberofStudents(m) >= m.getMaxCapacity();
            if (availability == Availability.OPEN && full || availability == Availability.FULL && !full) {
                continue;
            }
            Teacher teacher = m.getModuleTeacher();
            if (matches(wanted, m.getModuleCode(), m.getModuleName(), m.getDepartment(),
                    teacher.getName(), teacher.getEmail())) {
                found.add(m);
            }
        }
        return found;
    }

    /** Matches on name, email, or the code or name of a module the student is enrolled in. */
    public static List<Student> searchStudents(String query, EnrollmentStatus status) {
        String wanted = normalize(query);
        List<Student> found = new ArrayList<>();
        for (Student s : Student.getAllStudents()) {
            List<Enrollment> enrollments = s.getEnrollments();
            if (status == EnrollmentStatus.ENROLLED && enrollments.isEmpty()
                    || status == EnrollmentStatus.NOT_ENROLLED && !enrollments.isEmpty()) {
                continue;
            }
            if (matches(wanted, s.getName(), s.getEmail())
                    || enrollments.stream().anyMatch(e -> matches(wanted,
                            e.getModule().getModuleCode(), e.getModule().getModuleName()))) {
                found.add(s);
            }
        }
        return found;
    }

    private static String normalize(String text) {
        return text == null ? "" : text.trim().toLowerCase(Locale.ROOT);
    }

    private static boolean matches(String wanted, String... fields) {
        for (String field : fields) {
            if (normalize(field).contains(wanted)) {
                return true;
            }
        }
        return false;
    }
}
