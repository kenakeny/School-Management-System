/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Exception.java to edit this template
 */
package Exceptions;

/**
 *
 * @author Yousef
 */
public class AdminIDAlreadyExistsException extends Exception {

    
    public AdminIDAlreadyExistsException() {
    }

    public AdminIDAlreadyExistsException(String msg) {
        super(msg);
    }
}
