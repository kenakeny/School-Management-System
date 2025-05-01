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

    private String moduleCode;
    private String moduleName;
    private Teacher moduleTeacher;
    private int moduleCredits;
    private int maxCapacity;
    private String[] timeSlots = new String[3];
    private ArrayList<Assessment> assessments;
    private static ArrayList<Module> modules = new ArrayList<>();
    private final static String filename="Module.txt";
    public Module(String moduleCode, String moduleName, Teacher moduleTeacher, int moduleCredits, int maxCapacity) {
        try {
            this.moduleCode = moduleCode;
            this.moduleName = moduleName;
            this.moduleTeacher = moduleTeacher;
            this.moduleCredits = moduleCredits;
            this.maxCapacity = maxCapacity;
            this.timeSlots = new String[]{ "9-11", "11-1", "1-3" };
            this.assessments = new ArrayList<>();

            for (Module m : modules) {
                if (m.getModuleCode().equals(this.moduleCode) && m.getModuleName().equals(this.moduleName)) {
                    throw new Exception("Error: Module already exists.");
                }
            }
            modules.add(this);
            System.out.println("Module created successfully.");
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }

    public Module(String moduleCode, String moduleName, Teacher moduleTeacher, int moduleCredits, int maxCapacity, String[] timeSlots) {
        try {
            this.moduleCode = moduleCode;
            this.moduleName = moduleName;
            this.moduleTeacher = moduleTeacher;
            this.moduleCredits = moduleCredits;
            this.maxCapacity = maxCapacity;
            this.timeSlots = timeSlots;
            this.assessments = new ArrayList<>();
            
            for (Module m : modules) {
                if (m.getModuleCode().equals(this.moduleCode) && m.getModuleName().equals(this.moduleName)) {
                    throw new Exception("Error: Enrollment already exists.");
                }
            }

            modules.add(this);
            System.out.println("Enrollment created successfully.");
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }

    public String getModuleName() {
        return moduleName;
    }

    public Teacher getModuleTeacher() {
        return moduleTeacher;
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

    public static ArrayList<Module> getAllModules() {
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

    public void setModuleCode(String moduleCode) {
        this.moduleCode = moduleCode;
    }

    public void setMaxCapacity(int maxCapacity) {
        this.maxCapacity = maxCapacity;
    }

    public void printModuleDetails() {
        System.out.println("Module: " + moduleName + " (" + moduleCode + ")");
        System.out.println("Teacher: " + moduleTeacher.getName());
        System.out.println("Credits: " + moduleCredits);
        System.out.println("Max Students: " + maxCapacity);
        System.out.println("Time Slots: " + timeSlots[0] + " " + timeSlots[1] + " " + timeSlots[2]);
        System.out.println("Assessments: " + assessments);
    }

    public void addAssessment(Assessment assessment) {
        try {
            for (Assessment a : assessments) {
                if (a.getAssessmentName().equalsIgnoreCase(assessment.getAssessmentName())) {
                    throw new Exception("Error: An assessment with the name '" + assessment.getAssessmentName() + "' already exists in this module.");
                }
            }

            int g = assessment.getGradeMax();
            for (Assessment a1 : assessments) {
                g += a1.getGradeMax();
            }

            if (g > 100) {
                throw new Exception("Value exceeds 100 max grade.");
            }

            assessments.add(assessment);
            System.out.println("Assessment '" + assessment.getAssessmentName() + "' added successfully to " + this.moduleName);

        }
        catch (Exception e) {
            System.out.println(e);
        }
    }

    public ArrayList<Assessment> getAllAssessments() {
        return assessments;
    }

    public String[] getTimeSlots() {
        return timeSlots;
    }

    public static ArrayList<Module> getAvailableModules() {
        ArrayList<Module> availableModules = new ArrayList<>();
        for (Module m : modules) {
            if (m.getMaxCapacity() > Enrollment.numberofStudents(m)) {
                availableModules.add(m);
            }
        }
        return availableModules;
    }

        public static void saveModulesToFile() {
            try {
                File file = new File(filename);
                FileOutputStream fos = new FileOutputStream(file);
                ObjectOutputStream oos = new ObjectOutputStream(fos);
                oos.writeObject(modules);
                System.out.println("Modules saved to " + filename);
                oos.close();
            }
            catch (Exception e) {
                System.out.println(e);
            }
        }

        public static void loadModulesFromFile() {
            try {
                File file = new File(filename);
                FileInputStream fis = new FileInputStream(file);
                ObjectInputStream ois = new ObjectInputStream(fis);
                modules = (ArrayList<Module>) ois.readObject();
                System.out.println("Modules loaded from " + filename);
                ois.close();
            }
            catch (Exception e) {
                System.out.println(e);
            }
        }

}