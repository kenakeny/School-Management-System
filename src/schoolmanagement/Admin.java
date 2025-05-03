package schoolmanagement;
import Exceptions.*;
import java.util.*;
import java.io.*;


public class Admin extends Person implements Serializable {
    // Value stored in the existing admins.txt; changing it would make it unreadable.
    private static final long serialVersionUID = 0xC2ACC21C6A5DCF56L;

    private float salary;
    private static ArrayList<Admin> admins = new ArrayList<>();
    private static boolean loaded;
    private static final String filename="admins.txt";

    public Admin(String name, int age, String number, String email, String address, String password) {
        super(name, age, number, email, address, password);
        if (!createAccount(this))
            System.out.println("Account was not created");
    }
    public static boolean createAccount(Admin admin) {
        if (admin == null || !isValidEmail(admin.getEmail()) || isEmailRegistered(admin.getEmail())) {
            System.out.println("Error: Email is invalid or already registered.");
            return false;
        }
        getAllAdmins().add(admin);
        System.out.println("Account created successfully: " + admin.getEmail());
        return true;
    }

    public static boolean isEmailRegistered(String email) {
        for (Admin a : getAllAdmins()) {
            if (a.hasEmail(email)) {
                return true;
            }
        }
        return false;
    }

    public void setSalary(float salary) {
        this.salary = salary;
    }

    public float getSalary() {
        return salary;
    }

    public static ArrayList<Admin> getAllAdmins() {
        if (!loaded) {
            loadAdminsFromFile();
        }
        return admins;
    }


    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Salary: " + salary);
    }

    @Override
    public boolean changeEmail(String newEmail) {
        if (!isValidEmail(newEmail) || (!hasEmail(newEmail) && isEmailRegistered(newEmail))) {
            return false;
        }
        setEmail(newEmail);
        saveAdminsToFile();
        return true;
    }

    @Override
    public void saveAccounts() {
        saveAdminsToFile();
    }

    public void addModule(String moduleCode, String moduleName, Teacher moduleTeacher,
                       int moduleCredits, int maxCapacity, String[] timeSlots)
                       throws ModuleAlreadyExistsException {
        if (Module.findByCode(moduleCode) != null) {
            throw new ModuleAlreadyExistsException("Module with ID " + moduleCode + " already exists.");
        }
        // The constructor registers the module.
        new Module(moduleCode, moduleName, moduleTeacher, moduleCredits, maxCapacity, timeSlots);
        Module.saveModulesToFile();
        System.out.println("Module added successfully: " + moduleCode);
    }

    public void generateModuleReport(Module module) throws ModuleNotFoundException {
        Module existing = requireModule(module == null ? null : module.getModuleCode());
        int studentsEnrolled = Enrollment.numberofStudents(existing);
        System.out.println("Module Report:");
        System.out.println("ID: " + existing.getModuleCode());
        System.out.println("Teacher: " + existing.getModuleTeacher().getName());
        System.out.println("Name: " + existing.getModuleName());
        System.out.println("Students Enrolled: "+studentsEnrolled);
        System.out.println("Maximum Capacity: "+ existing.getMaxCapacity());
        if (studentsEnrolled >= existing.getMaxCapacity()){
            System.out.println("Module Max Capacity Reached");
        } else {
            System.out.println((existing.getMaxCapacity() - studentsEnrolled) + " Slots are empty");
        }
    }

    /** Edits the module in place, so its assessments, credits and department survive. */
    public void updateModule(String moduleCode, String moduleName, Teacher moduleTeacher,
                             int maxCapacity, String[] timeSlots) throws ModuleNotFoundException {
        Module module = requireModule(moduleCode);
        int enrolled = Enrollment.numberofStudents(module);
        if (maxCapacity < enrolled) {
            throw new IllegalArgumentException("Capacity cannot be lower than the " + enrolled + " students already enrolled.");
        }
        // shortcut: students keep their time slot even if it is no longer offered; reassign them
        // here if timetables ever need to be strict.
        module.update(moduleName, moduleTeacher, maxCapacity, timeSlots);
        Module.saveModulesToFile();
        System.out.println("Module updated successfully: " + moduleCode);
    }

    /** Removes the module together with its enrollments and their marks. */
    public static void removeModule(Module module) throws ModuleNotFoundException {
        Module existing = requireModule(module == null ? null : module.getModuleCode());
        Enrollment.removeModuleEnrollments(existing.getModuleCode());
        Module.getAllModules().remove(existing);
        Module.saveModulesToFile();
        System.out.println("Module removed successfully: " + existing.getModuleCode());
    }

    private static Module requireModule(String moduleCode) throws ModuleNotFoundException {
        Module module = Module.findByCode(moduleCode);
        if (module == null) {
            throw new ModuleNotFoundException("Module not found: " + moduleCode);
        }
        return module;
    }

    public static void saveAdminsToFile() {
        DataStore.save(filename, getAllAdmins());
    }

    public static void loadAdminsFromFile() {
        admins = DataStore.loadList(filename);
        loaded = true;
    }
}
