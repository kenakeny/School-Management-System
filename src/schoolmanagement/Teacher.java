package schoolmanagement;

import java.io.*;
import java.util.*;
import java.io.Serializable;

public class Teacher extends Person implements Serializable {
    private String Qualification;
    private static final long serialVersionUID = 1L;  // Added for serialization

    private static ArrayList<Teacher> teachers = new ArrayList<>();
    private static boolean loaded;
    private static final String filename = "teachers.txt";

    public Teacher(String name, int age, String number, String email, String address, String password) {
        super(name, age, number, email, address, password);
        if (!createAccount(this))
            System.out.println("Account was not created");
    }

    public void setQualification(String Qualification){
        this.Qualification = Qualification;
    }

    public String getQualification() {
        return Qualification;
    }

    public static ArrayList<Teacher> getAllTeachers() {
        if (!loaded) {
            loadTeachersFromFile();
        }
        return teachers;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Qualification: " + Qualification);

    }

    public static boolean createAccount(Teacher teacher) {
        if (teacher == null || !isValidEmail(teacher.getEmail()) || isEmailRegistered(teacher.getEmail())) {
            System.out.println("Error: Email is invalid or already registered.");
            return false;
        }
        getAllTeachers().add(teacher);
        System.out.println("Account created successfully: " + teacher.getEmail());
        return true;
    }

    public static Teacher findByEmail(String email) {
        for (Teacher t : getAllTeachers()) {
            if (t.hasEmail(email)) {
                return t;
            }
        }
        return null;
    }

    public static boolean isEmailRegistered(String email) {
        return findByEmail(email) != null;
    }

    @Override
    public boolean changeEmail(String newEmail) {
        if (!isValidEmail(newEmail) || (!hasEmail(newEmail) && isEmailRegistered(newEmail))) {
            return false;
        }
        // Collected before the change: modules find their teacher by email.
        List<Module> taught = new ArrayList<>();
        for (Module m : Module.getAllModules()) {
            if (hasEmail(m.getModuleTeacher().getEmail())) {
                taught.add(m);
            }
        }
        setEmail(newEmail);
        for (Module m : taught) {
            m.setModuleTeacher(this);
        }
        saveTeachersToFile();
        if (!taught.isEmpty()) {
            Module.saveModulesToFile();
        }
        return true;
    }

    @Override
    public void saveAccounts() {
        saveTeachersToFile();
    }

    public static void saveTeachersToFile() {
        DataStore.save(filename, getAllTeachers());
    }

    public static void loadTeachersFromFile() {
        teachers = DataStore.loadList(filename);
        loaded = true;
    }

}
