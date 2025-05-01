package schoolmanagement;
import java.util.*;
import java.io.*;

public class Enrollment implements Serializable {
    private Student student;
    private Module module;
    private String timeSlot;
    private HashMap<Assessment, Double> marks;
    private float finalGrade;
    private static ArrayList<Enrollment> enrollments = new ArrayList<>();
    private static final String filename = "enrollment.txt";
    private static final long serialVersionUID = 1L;  // Added for serialization 

   public Enrollment(Student student, Module module, String timeSlot) {
    try {
        this.student = student;
        this.module = module;
        this.timeSlot = timeSlot;
        this.marks = new HashMap<>();

        boolean enrollmentExists = false;
        for (Enrollment e : getAllEnrollments()) {
            if (e.getStudent().getEmail().equals(student.getEmail()) && 
                e.getModule().getModuleCode().equals(module.getModuleCode())) {
                enrollmentExists = true;
                System.out.println("Error: Enrollment already exists.");
                break;
            }
        }

        if (!enrollmentExists) {
            enrollments.add(this);
            saveEnrollmentsToFile();
            System.out.println("Enrollment created successfully.");
        }

    } catch (Exception e) {
        System.out.println("Error during enrollment creation: " + e.getMessage());
    }
}

    public void setStudent(Student student) {
        this.student = student;
    }

    public void setModule(Module module) {
        this.module = module;
    }

    public void setTimeSlot(String timeSlot) {
        this.timeSlot = timeSlot;
    }

    public void setMarks(Assessment assessment, double mark) {
        if (this.marks == null) {
            this.marks = new HashMap<>();
        }
        
        // Calculate current total marks
        double currentTotal = 0;
        for (Map.Entry<Assessment, Double> entry : marks.entrySet()) {
            currentTotal += entry.getValue();
        }
        
        // Check if adding this mark would exceed 100
        if (currentTotal + mark > 100) {
            System.out.println("Error: Total marks cannot exceed 100.");
            System.out.println("Current marks total: " + currentTotal);
            return;
        }
        
        // Only add mark if it's within the assessment's maximum grade
        if (mark <= assessment.getGradeMax()) {
            this.marks.put(assessment, mark);
        } else {
            System.out.println("Error: Mark exceeds assessment maximum grade of " + assessment.getGradeMax());
        }
    }

    public Student getStudent() {
        return student;
    }

    public Module getModule() {
        return module;
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    public HashMap<Assessment, Double> getMarks() {
        return marks;
    }

    public static ArrayList<Enrollment> getAllEnrollments() {
        // Ensure enrollments are loaded from file if the list is empty
        if (enrollments.isEmpty()) {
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

    public void displayMarks() {
        if (marks == null || marks.isEmpty()) {
            System.out.println("No marks recorded yet.");
            return;
        }
        
        System.out.println("Marks for " + student.getName() + " in " + module.getModuleName() + ":");
        for (Map.Entry<Assessment, Double> entry : marks.entrySet()) {
            System.out.println(entry.getKey().getAssessmentName() + ": " + entry.getValue());
        }
    }

    public static ArrayList<Student> getStudentsInTimeSlot(Module module, String timeSlot) {
        ArrayList<Student> students = new ArrayList<>();
        for (Enrollment e : getAllEnrollments()) {
            if (e.getModule().equals(module) && e.getTimeSlot().equals(timeSlot)) {
                students.add(e.getStudent());
            }
        }
        return students;
    }

    public static boolean enrollStudentInTimeSlot(Student student, Module module, String timeSlot) {
        // Check if student is already enrolled in this module
        for (Enrollment e : getAllEnrollments()) {
            if (e.getStudent().getEmail().equals(student.getEmail()) && 
                e.getModule().getModuleCode().equals(module.getModuleCode())) {
                System.out.println("Error: Student is already enrolled in this module.");
                return false;
            }
        }
        
        // Count student's current enrollments
        int currentEnrollments = 0;
        for (Enrollment e : getAllEnrollments()) {
            if (e.getStudent().getEmail().equals(student.getEmail())) {
                currentEnrollments++;
            }
        }
        
        // Check if student already has maximum enrollments (6)
        if (currentEnrollments >= 6) {
            System.out.println("Error: Student cannot enroll in more than 6 modules.");
            return false;
        }

        // Create new enrollment
        new Enrollment(student, module, timeSlot);
        System.out.println("Student enrolled successfully in time slot: " + timeSlot);
        return true;
    }

    public void editEnrollment(String newTimeSlot) {
        this.timeSlot = newTimeSlot;
        saveEnrollmentsToFile();  // Save changes to file
        System.out.println("Enrollment updated: New timeslot is " + newTimeSlot);
    }

    public static int numberofStudents(Module m) {
        int counter = 0;
        for (Enrollment e : getAllEnrollments()) {
            if (e.getModule().getModuleCode().equals(m.getModuleCode())) {
                counter++;
            }
        }
        return counter;
    }

    public static void saveEnrollmentsToFile() {
        try {
            File file = new File(filename);
            FileOutputStream fos = new FileOutputStream(file);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(enrollments);
            oos.close();
            fos.close();
            System.out.println("Enrollments saved to " + filename);
        }
        catch (IOException e) {
            System.out.println("Error saving enrollments: " + e.getMessage());
        }
    }

    public static void loadEnrollmentsFromFile() {
        try {
            File file = new File(filename);
            if (!file.exists()) {
                System.out.println("No enrollment file found. Starting with empty enrollment list.");
                return;
            }
            
            FileInputStream fis = new FileInputStream(file);
            ObjectInputStream ois = new ObjectInputStream(fis);
            enrollments = (ArrayList<Enrollment>) ois.readObject();
            ois.close();
            fis.close();
            System.out.println("Enrollments loaded from " + filename + ": " + enrollments.size() + " records");
        }
        catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading enrollments: " + e.getMessage());
            
        }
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