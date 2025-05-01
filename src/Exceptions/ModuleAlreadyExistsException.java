/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Exception.java to edit this template
 */
package Exceptions;

/**
 *
 * @author Yousef
 */
public class ModuleAlreadyExistsException extends Exception {

   
    public ModuleAlreadyExistsException() {
    }

    public ModuleAlreadyExistsException(String msg) {
        super(msg);
    }
}
