package schoolmanagement;
import java.io.*;
public abstract class Person implements Serializable {
    // Value stored in the existing data files; changing it would make them unreadable.
    private static final long serialVersionUID = 0xEEE2F5828DB9B432L;

    private String name;
    private int age;
    private String number;
    private String email;
    private String address;
    private String password;

    public Person(String name, int age, String number, String email, String address, String password) {
        this.name = name;
        this.age = age;
        this.number = number;
        setEmail(email);
        this.address = address;
        this.password = password;
    }

    public void setEmail(String Email){
        this.email = Email == null ? null : Email.trim();
    }
    public void setPassword(String password){
        this.password=password;
    }
    public void setName(String name){
        this.name=name;
    }
    public void setAge(int age){
        this.age = age;
    }
    public void setNumber(String number){
        this.number = number;
    }
    public void setAddress(String address){
        this.address = address;
    }

    public String getEmail(){return this.email;}
    public String getPassword(){return this.password;}
    public String getName(){return this.name;}
    public int getAge(){return age;}
    public String getNumber(){return number;}
    public String getAddress(){return address;}

    public static boolean isValidEmail(String email) {
        return email != null && email.trim().matches("[^@\\s]+@[^@\\s]+");
    }

    /** Emails identify accounts, so they compare without regard to case or surrounding space. */
    public boolean hasEmail(String other) {
        return email != null && other != null && email.equalsIgnoreCase(other.trim());
    }

    public void displayInfo()
    {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Phone: " + number);
        System.out.println("Email: " + email);
        System.out.println("Address: " + address);
    }


    public boolean login(String email, String password) {
        return hasEmail(email) && this.password != null && this.password.equals(password);
    }

    /**
     * Changes the email and carries the records that refer to it along.
     * Returns false if it is invalid or belongs to another account of the same type.
     */
    public abstract boolean changeEmail(String newEmail);

    /** Saves the file that holds this type of account. */
    public abstract void saveAccounts();
}
