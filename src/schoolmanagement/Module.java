/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author arej mohamed

*/
package schoolmanagement;
import java.util.*;
import java.io.*;

public class Module implements Serializable {
    // Value stored in the existing Module.txt; changing it would make saved data unreadable.
    private static final long serialVersionUID = 0x5F8D4DD7934AFF72L;
    private static final String[] DEFAULT_TIME_SLOTS = {"9-11", "11-1", "1-3"};

    private String moduleCode;
    private String moduleName;
    private Teacher moduleTeacher;
    private int moduleCredits;
    private int maxCapacity;
    private String[] timeSlots;
    private ArrayList<Assessment> assessments;
    private String department;  // null in files written before departments existed
    private static ArrayList<Module> modules = new ArrayList<>();
    private static boolean loaded;
    private final static String filename="Module.txt";

    public Module(String moduleCode, String moduleName, Teacher moduleTeacher, int moduleCredits, int maxCapacity) {
        this(moduleCode, moduleName, moduleTeacher, moduleCredits, maxCapacity, DEFAULT_TIME_SLOTS);
    }

    /** Creates and registers the module; throws IllegalArgumentException if it is invalid or the code is taken. */
    public Module(String moduleCode, String moduleName, Teacher moduleTeacher, int moduleCredits, int maxCapacity, String[] timeSlots) {
        if (moduleCode == null || moduleCode.isBlank()) {
            throw new IllegalArgumentException("Module code cannot be empty.");
        }
        if (findByCode(moduleCode) != null) {
            throw new IllegalArgumentException("Module " + moduleCode + " already exists.");
        }
        if (moduleCredits <= 0) {
            throw new IllegalArgumentException("Credits must be a positive number.");
        }
        this.moduleCode = moduleCode.trim();
        this.moduleCredits = moduleCredits;
        this.assessments = new ArrayList<>();
        update(moduleName, moduleTeacher, maxCapacity, timeSlots);
        getAllModules().add(this);
    }

    /** Validates every value before changing any of them. */
    void update(String name, Teacher teacher, int capacity, String[] slots) {
        if (name == null || name.isBlank() || teacher == null || capacity <= 0 || slots == null || slots.length == 0) {
            throw new IllegalArgumentException("A name, a teacher, a positive capacity and a time slot are required.");
        }
        this.moduleName = name.trim();
        this.moduleTeacher = teacher;
        this.maxCapacity = capacity;
        this.timeSlots = slots.clone();
    }

    public static Module findByCode(String code) {
        if (code != null) {
            for (Module m : getAllModules()) {
                if (m.moduleCode.equalsIgnoreCase(code.trim())) {
                    return m;
                }
            }
        }
        return null;
    }

    public String getModuleName() {
        return moduleName;
    }

    /** The teacher's current account; the copy saved with the module can be out of date. */
    public Teacher getModuleTeacher() {
        Teacher current = moduleTeacher == null ? null : Teacher.findByEmail(moduleTeacher.getEmail());
        return current != null ? current : moduleTeacher;
    }

    public int getModuleCredits() {
        return moduleCredits;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public String getModuleCode() {
        return moduleCode;
    }

    public String getDepartment() {
        return department == null ? "" : department;
    }

    public static ArrayList<Module> getAllModules() {
        if (!loaded) {
            loadModulesFromFile();
        }
        return modules;
    }

    public void setModuleName(String name) {
        this.moduleName = name;
    }

    public void setModuleTeacher(Teacher teacher) {
        this.moduleTeacher = teacher;
    }

    public void setModuleCredits(int credits) {
        this.moduleCredits = credits;
    }

    public void setMaxCapacity(int maxCapacity) {
        this.maxCapacity = maxCapacity;
    }

    public void setDepartment(String department) {
        this.department = department == null ? "" : department.trim();
    }

    public void printModuleDetails() {
        System.out.println("Module: " + moduleName + " (" + moduleCode + ")");
        System.out.println("Teacher: " + getModuleTeacher().getName());
        System.out.println("Credits: " + moduleCredits);
        System.out.println("Max Students: " + maxCapacity);
        System.out.println("Time Slots: " + String.join(" ", timeSlots));
        System.out.println("Assessments: " + assessments.size());
    }

    /** Adds the assessment unless its name is taken or the module total would exceed 100. */
    public boolean addAssessment(Assessment assessment) {
        if (assessment == null || assessment.getAssessmentName().isBlank()
                || assessment.getGradeMax() <= 0 || assessments.contains(assessment)) {
            return false;
        }
        int total = assessment.getGradeMax();
        for (Assessment a : assessments) {
            total += a.getGradeMax();
        }
        if (total > 100) {
            return false;
        }
        assessments.add(assessment);
        return true;
    }

    public ArrayList<Assessment> getAllAssessments() {
        return assessments;
    }

    public String[] getTimeSlots() {
        return timeSlots;
    }

    public static ArrayList<Module> getAvailableModules() {
        ArrayList<Module> availableModules = new ArrayList<>();
        for (Module m : getAllModules()) {
            if (m.getMaxCapacity() > Enrollment.numberofStudents(m)) {
                availableModules.add(m);
            }
        }
        return availableModules;
    }

    public static void saveModulesToFile() {
        DataStore.save(filename, getAllModules());
    }

    public static void loadModulesFromFile() {
        modules = DataStore.loadList(filename);
        loaded = true;
    }

}
