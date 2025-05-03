package schoolmanagement;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Student extends Person implements Serializable {
    private String guardContact;
    private static ArrayList<Student> students = new ArrayList<>();
    private static boolean loaded;
    private final static String filename = "students.txt";
    private static final long serialVersionUID = 1L;  // Serialization

    // Constructor
    public Student(String name, int age, String number, String email, String address, String password) {
        super(name, age, number, email, address, password);

        if (!createAccount(this)) {
            System.out.println("Account was not created");
        }
    }

    public void setGuardContact(String guardContact) {
        this.guardContact = guardContact;
        saveStudentsToFile();  // Save the changes
    }

    public String getGuardContact() {
        return guardContact;
    }



    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Student name: " + getName() + ", Guardian Contact: " + guardContact);
    }

    public static boolean createAccount(Student student) {
        if (student == null || !isValidEmail(student.getEmail()) || isEmailRegistered(student.getEmail())) {
            System.out.println("Error: Email is invalid or already registered.");
            return false;
        }
        getAllStudents().add(student);
        saveStudentsToFile();
        System.out.println("Account created successfully: " + student.getEmail());
        return true;
    }

    public static Student findByEmail(String email) {
        for (Student s : getAllStudents()) {
            if (s.hasEmail(email)) {
                return s;
            }
        }
        return null;
    }

    public static boolean isEmailRegistered(String email) {
        return findByEmail(email) != null;
    }

    public static Student loginStudent(String email, String password) {
        for (Student s : getAllStudents()) {
            if (s.login(email, password)) {
                return s;
            }
        }
        return null;  // No matching student found
    }

    @Override
    public boolean changeEmail(String newEmail) {
        if (!isValidEmail(newEmail) || (!hasEmail(newEmail) && isEmailRegistered(newEmail))) {
            return false;
        }
        // Collected before the change: enrollments find their student by email.
        List<Enrollment> mine = getEnrollments();
        setEmail(newEmail);
        for (Enrollment e : mine) {
            e.setStudent(this);
        }
        saveStudentsToFile();
        if (!mine.isEmpty()) {
            Enrollment.saveEnrollmentsToFile();
        }
        return true;
    }

    @Override
    public void saveAccounts() {
        saveStudentsToFile();
    }

public static boolean manageAccount(String email, String newName, String newPassword) {
    Student student = findByEmail(email);
    if (student == null) {
        System.out.println("Error: Student with email " + email + " not found.");
        return false;
    }
    if (newName != null && !newName.isBlank()) {
        student.setName(newName);
    }
    if (newPassword != null && !newPassword.isEmpty()) {
        student.setPassword(newPassword);
    }
    saveStudentsToFile();
    System.out.println("Student information updated successfully!");
    return true;
}
    public void cancelEnrollment(Enrollment enrollment) {
        if (enrollment != null && Enrollment.getAllEnrollments().contains(enrollment)) {
            // Check if this student is enrolled in this enrollment
            if (!hasEmail(enrollment.getStudent().getEmail())) {
                System.out.println("Not Enrolled.");
                return;
            }

            Enrollment.getAllEnrollments().remove(enrollment);
            Enrollment.saveEnrollmentsToFile();  // Save the changes
            System.out.println("Enrollment has been cancelled.");
        } else {
            System.out.println("Enrollment not found.");
        }
    }

    // Cancel enrollment by
    public boolean cancelEnrollmentByModule(String moduleCode) {
        for (Enrollment e : getEnrollments()) {
            if (e.getModule().getModuleCode().equalsIgnoreCase(moduleCode)) {
                cancelEnrollment(e);
                return true;
            }
        }
        System.out.println("No enrollment found for module " + moduleCode);
        return false;
    }

    public void updateEnrollment(Enrollment enrollment, Module module) {
        if (!getEnrollments().contains(enrollment) || module == null) {
            System.out.println("Error: Enrollment not found.");
            return;
        }
        try {
            enrollment.changeModule(module, enrollment.getTimeSlot());
        } catch (IllegalArgumentException e) {
            System.out.println("Error updating enrollment: " + e.getMessage());
        }
    }

    public static ArrayList<Student> getAllStudents() {
        // A flag rather than isEmpty(): an emptied list must not be re-read from disk.
        if (!loaded) {
            loadStudentsFromFile();
        }
        return students;
    }

    // View modules that student is enrolled in
    public void viewModules() {
        System.out.println("Modules enrolled for " + this.getName() + ":");
        List<Enrollment> mine = getEnrollments();
        for (Enrollment e : mine) {
            System.out.println("- " + e.getModule().getModuleName() + " (" + e.getModule().getModuleCode() + ") at " + e.getTimeSlot());
        }
        if (mine.isEmpty()) {
            System.out.println("You are not enrolled in any modules.");
        }
    }

    // Get enrollments for this student
    public ArrayList<Enrollment> getEnrollments() {
        ArrayList<Enrollment> studentEnrollments = new ArrayList<>();

        for (Enrollment e : Enrollment.getAllEnrollments()) {
            if (hasEmail(e.getStudent().getEmail())) {
                studentEnrollments.add(e);
            }
        }

        return studentEnrollments;
    }

    // Count number of enrollments
    public int getEnrollmentCount() {
        return getEnrollments().size();
    }

    public boolean enrollInModule(Module module, String timeSlot) {
        return Enrollment.enrollStudentInTimeSlot(this, module, timeSlot);
    }

    public static void saveStudentsToFile() {
        DataStore.save(filename, getAllStudents());
    }

    public static void loadStudentsFromFile() {
        students = DataStore.loadList(filename);
        loaded = true;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        return Objects.equals(getEmail(), ((Student) obj).getEmail());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getEmail());
    }


}
