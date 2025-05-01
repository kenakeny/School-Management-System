/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package schoolmanagement;

public class Session {
    
    private static Person currentUser;

    public static void setCurrentUser(Person user) {
        currentUser = user;
    }

    public static Person getCurrentUser() {
        return currentUser;
    }
}
