package schoolmanagement;
import Exceptions.*;
import java.util.*;
import java.io.*;


public class Admin extends Person implements Serializable {
    private float salary;
    private static ArrayList<Admin> admins = new ArrayList<>();
    private static final String filename="admins.txt";

    public Admin(String name, int age, String number, String email, String address, String password) {
        super(name, age, number, email, address, password);
        if (!createAccount(this))
            System.out.println("It already exists");
    }
    public static boolean createAccount(Admin admin) {
        for (Admin a : admins) {
            if (a.getEmail().equals(admin.getEmail())) {
                System.out.println("Error: Email is already registered.");
                return false;
            }
        }
        admins.add(admin);
        System.out.println("Account created successfully: " + admin.getEmail());
        return true;
    }

    public void setSalary(float salary) {
        this.salary = salary;
    }

    public float getSalary() {
        return salary;
    }

    public static ArrayList<Admin> getAllAdmins() {
        return admins;
    }
   

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Salary: " + salary);
    }

    @Override
    public boolean login(String email, String password) {
        return this.getEmail().equals(email) && this.getPassword().equals(password);
    }

   public void addModule(String moduleCode, String moduleName, Teacher moduleTeacher, 
                      int moduleCredits, int maxCapacity, String[] timeSlots) 
                      throws ModuleAlreadyExistsException {
    for (Module existingModule : Module.getAllModules()) {
        if (existingModule.getModuleCode().equals(String.valueOf(moduleCode))) {
            throw new ModuleAlreadyExistsException("Module with ID " + moduleCode + " already exists.");
        }
        }

        Module newModule = new Module(moduleCode, moduleName, moduleTeacher, moduleCredits, maxCapacity, timeSlots);
        Module.getAllModules().add(newModule);
        System.out.println("Module added successfully: " + moduleCode);
    }

    public void generateModuleReport(Module module) throws ModuleNotFoundException {
        if (Module.getAllModules().contains(module)) {
            int studentsEnrolled = Enrollment.numberofStudents(module);
            System.out.println("Module Report:");
            System.out.println("ID: " + module.getModuleCode());
            System.out.println("Teacher: " + module.getModuleTeacher().getName());
            System.out.println("Name: " + module.getModuleName());
            System.out.println("Students Enrolled: "+studentsEnrolled);
            System.out.println("Maximum Capacity: "+ module.getMaxCapacity());
            if (studentsEnrolled >= module.getMaxCapacity()){
                System.out.println("Module Max Capacity Reached");
            } else {
                int emptySlots=module.getMaxCapacity()-studentsEnrolled;
                System.out.println(emptySlots+" Slots are empty");
            }
        } else {
            throw new ModuleNotFoundException("Module not found: " + module.getModuleCode());
        }
    }

    public void updateModule(Module module) throws ModuleNotFoundException {
    int index = Module.getAllModules().indexOf(module);
    if (index == -1) {
        throw new ModuleNotFoundException("Module not found: " + module.getModuleCode());
    }
    Module.getAllModules().set(index, module);
    System.out.println("Module updated successfully: " + module.getModuleCode());
    }

    public static void removeModule(Module module) throws ModuleNotFoundException {
        if (Module.getAllModules().remove(module)) {
            System.out.println("Module removed successfully: " + module.getModuleCode());
        } else {
            throw new ModuleNotFoundException("Module not found: " + module.getModuleCode());
        }
    }   
    public static void saveِAdminsToFile() {
        try {
            File file = new File(filename);
            FileOutputStream fos = new FileOutputStream(file);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(admins);
            System.out.println("Admins saved to " + filename);
            oos.close();
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void loadAdminsFromFile() {
        try {
            File file = new File(filename);
            FileInputStream fis = new FileInputStream(file);
            ObjectInputStream ois = new ObjectInputStream(fis);
            admins = (ArrayList<Admin>) ois.readObject();
            System.out.println("Admins loaded from " + filename);
            ois.close();
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }
}