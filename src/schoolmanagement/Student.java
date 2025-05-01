package schoolmanagement;
import java.io.*;
import java.util.ArrayList;
import java.util.Objects;

public class Student extends Person implements Serializable {
    private String guardContact;
    private static ArrayList<Student> students = new ArrayList<>();
    private final static String filename = "students.txt";
    private static final long serialVersionUID = 1L;  // Serialization 
    
    // Constructor
    public Student(String name, int age, String number, String email, String address, String password) {
        super(name, age, number, email, address, password);
        this.guardContact = guardContact;
        
        if (!createAccount(this)) {
            System.out.println("Account already exists");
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
    try {
        if (students.isEmpty()) {
            loadStudentsFromFile();
        }

        for (Student s : students) {
            if (s.getEmail().equals(student.getEmail())) {
                System.out.println("Error: Email is already registered.");
                return false;
            }
        }

        students.add(student);
        saveStudentsToFile();
        System.out.println("Account created successfully: " + student.getEmail());
        return true;

    } catch (Exception e) {
        System.out.println("An error occurred while creating account: " + e.getMessage());
        
        return false;
    }
}

    public boolean login(String email, String password) {
        return this.getEmail().equals(email) && this.getPassword().equals(password);
    }
    
    public static Student loginStudent(String email, String password) {
        // Ensure students are loaded
        if (students.isEmpty()) {
            loadStudentsFromFile();
        }
        
        for (Student s : students) {
            if (s.getEmail().equals(email) && s.getPassword().equals(password)) {
                return s;
            }
        }
        return null;  // No matching student found
    }

public static boolean manageAccount(String email, String newName, String newPassword) {
    try {
        if (students.isEmpty()) {
            loadStudentsFromFile();
        }

        for (Student student : students) {
            if (student.getEmail().equals(email)) {
                if (newName != null && !newName.isEmpty()) {
                    student.setName(newName);
                }

                if (newPassword != null && !newPassword.isEmpty()) {
                    student.setPassword(newPassword);
                }

                saveStudentsToFile();
                System.out.println("Student information updated successfully!");
                return true;
            }
        }

        System.out.println("Error: Student with email " + email + " not found.");
        return false;

    } catch (Exception e) {
        System.out.println("An error occurred while managing account: " + e.getMessage());
        
        return false;
    }
}
    public void cancelEnrollment(Enrollment enrollment) {
        if (enrollment != null && Enrollment.getAllEnrollments().contains(enrollment)) {
            // Check if this student is enrolled in this enrollment
            if (!enrollment.getStudent().getEmail().equals(this.getEmail())) {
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
    try {
        for (Enrollment e : Enrollment.getAllEnrollments()) {
            if (e.getStudent().getEmail().equals(this.getEmail()) &&
                e.getModule().getModuleCode().equals(moduleCode)) {

                Enrollment.getAllEnrollments().remove(e);
                Enrollment.saveEnrollmentsToFile();
                System.out.println("Enrollment in module " + moduleCode + " has been cancelled.");
                return true;
            }
        }

        System.out.println("No enrollment found for module " + moduleCode);
        return false;

    } catch (Exception e) {
        System.out.println("An error occurred while canceling enrollment: " + e.getMessage());
        
        return false;
    }
}

    public void updateEnrollment(Enrollment enrollment, Module module) {
    try {
        if (!Enrollment.getAllEnrollments().contains(enrollment)) {
            System.out.println("Error: Enrollment not found.");
            return;
        }

        if (!enrollment.getStudent().getEmail().equals(this.getEmail())) {
            System.out.println("Error: This enrollment does not belong to you.");
            return;
        }

        enrollment.setModule(module);
        Enrollment.saveEnrollmentsToFile();
        System.out.println("Enrollment updated successfully!");

    } catch (Exception e) {
        System.out.println("Error updating enrollment: " + e.getMessage());
    }
}

    public static ArrayList<Student> getAllStudents() {
        // Ensure students are loaded from file if the list is empty
        if (students.isEmpty()) {
            loadStudentsFromFile();
        }
        return students;
    }
    
    // View modules that student is enrolled in
    public void viewModules() {
        boolean hasModules = false;
        System.out.println("Modules enrolled for " + this.getName() + ":");
        
        for (Enrollment e : Enrollment.getAllEnrollments()) {
            if (e.getStudent().getEmail().equals(this.getEmail())) {
                System.out.println("- " + e.getModule().getModuleName() + " (" + e.getModule().getModuleCode() + ") at " + e.getTimeSlot());
                hasModules = true;
            }
        }
        
        if (!hasModules) {
            System.out.println("You are not enrolled in any modules.");
        }
    }
    
    // Get enrollments for this student
    public ArrayList<Enrollment> getEnrollments() {
        ArrayList<Enrollment> studentEnrollments = new ArrayList<>();
        
        for (Enrollment e : Enrollment.getAllEnrollments()) {
            if (e.getStudent().getEmail().equals(this.getEmail())) {
                studentEnrollments.add(e);
            }
        }
        
        return studentEnrollments;
    }
    
    // Count number of enrollments
    public int getEnrollmentCount() {
        int count = 0;
        for (Enrollment e : Enrollment.getAllEnrollments()) {
            if (e.getStudent().getEmail().equals(this.getEmail())) {
                count++;
            }
        }
        return count;
    }
    
    public void enrollInModule(Module module, String timeSlot) {
    try {
        if (module == null) {
            System.out.println("Error: Invalid module.");
            return;
        }

        for (Enrollment e : Enrollment.getAllEnrollments()) {
            if (e.getStudent().getEmail().equals(this.getEmail()) &&
                e.getModule().getModuleCode().equals(module.getModuleCode())) {
                System.out.println("Error: Already enrolled in this module.");
                return;
            }
        }

        if (getEnrollmentCount() >= 6) {
            System.out.println("Error: You cannot enroll in more than 6 modules.");
            return;
        }

        if (Enrollment.enrollStudentInTimeSlot(this, module, timeSlot)) {
            System.out.println("Successfully enrolled in module: " + module.getModuleCode() + " at " + timeSlot);
        } else {
            System.out.println("Error: Enrollment failed.");
        }

    } catch (Exception e) {
        System.out.println("Error during enrollment: " + e.getMessage());
    }
}
    
    public static void saveStudentsToFile() {
        try {
            File file = new File(filename);
            FileOutputStream fos = new FileOutputStream(file);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(students);
            oos.close();
            fos.close();
            System.out.println("Students saved to " + filename);
        }
        catch (IOException e) {
            System.out.println("Error saving students: " + e.getMessage());
            
        }
    }

    public static void loadStudentsFromFile() {
        try {
            File file = new File(filename);
            if (!file.exists()) {
                System.out.println("No student file found. Starting with empty student list.");
                return;
            }
            
            FileInputStream fis = new FileInputStream(file);
            ObjectInputStream ois = new ObjectInputStream(fis);
            students = (ArrayList<Student>) ois.readObject();
            ois.close();
            fis.close();
            System.out.println("Students loaded from " + filename + ": " + students.size() + " records");
        }
        catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading students: " + e.getMessage());
            
        }
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        if (!super.equals(obj)) return false;
        
        Student student = (Student) obj;
        return Objects.equals(getEmail(), student.getEmail());
    }
    
    
}