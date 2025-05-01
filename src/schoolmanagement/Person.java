package schoolmanagement;
import java.io.*;
public abstract class Person implements Serializable {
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
        this.email = email;
        this.address = address;
        this.password = password;
    }
    
    public void setEmail(String Email){ 
        this.email=Email;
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
    
    public void displayInfo()
    {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Phone: " + number);
        System.out.println("Email: " + email);
        System.out.println("Address: " + address);
    }


    public abstract boolean login(String email, String password);
}
