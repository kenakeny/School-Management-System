package schoolmanagement;

import java.io.*;
import java.util.*;
import java.io.Serializable;

public class Teacher extends Person implements Serializable {
    private String Qualification;
    private static final long serialVersionUID = 1L;  // Added for serialization 

    private static ArrayList<Teacher> teachers = new ArrayList<>();
    
    public Teacher(String name, int age, String number, String email, String address, String password) {
        super(name, age, number, email, address, password);
        if (!createAccount(this))
            System.out.println("It already exists");
    }
    
    public void setQualification(String Qualification){
        this.Qualification = Qualification;
    }

    public String getQualification() {
        return Qualification;
    }

    public static ArrayList<Teacher> getAllTeachers() {
        return teachers;
    }
    
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Qualification: " + Qualification);

    }



    public boolean login(String email, String password) {
        return this.getEmail().equals(email) && this.getPassword().equals(password);
    }


    public static boolean createAccount(Teacher teacher) {
        for (Teacher t : teachers) {
            if (t.getEmail().equals(teacher.getEmail())) {
                System.out.println("Error: Email is already registered.");
                return false;
            }
        }
        teachers.add(teacher);
        System.out.println("Account created successfully: " + teacher.getEmail());
        return true;
    }

    public static void saveTeachersToFile() {
    try {
        File file = new File("teachers.txt");
        FileOutputStream fos = new FileOutputStream(file);
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        oos.writeObject(teachers);
        oos.close();
        fos.close();
        System.out.println("Teachers saved to teachers.txt");
    } catch (IOException e) {
        System.out.println("Error saving Teachers: " + e.getMessage());
        ;
    }
}

public static void loadTeachersFromFile() {
    try {
        File file = new File("teachers.txt");
        if (!file.exists()) {
            System.out.println("No file found. Starting with empty Teacher list.");
            teachers = new ArrayList<>(); // ensure initialization
            return;
        }

        FileInputStream fis = new FileInputStream(file);
        ObjectInputStream ois = new ObjectInputStream(fis);
        teachers = (ArrayList<Teacher>) ois.readObject();
        ois.close();
        fis.close();
        System.out.println("Teachers loaded from teachers.txt: " + teachers.size() + " records");
    } catch (IOException | ClassNotFoundException e) {
        System.out.println("Error loading teachers: " + e.getMessage());
        
    }
}

}