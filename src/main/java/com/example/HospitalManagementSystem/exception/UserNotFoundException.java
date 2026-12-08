/*
 * Reports that a requested user was not found.
 */

package com.example.HospitalManagementSystem.exception;

import java.util.*;


public class UserNotFoundException extends RuntimeException{

    // Keep the message for the missing user.
    public UserNotFoundException(String message){
        super(message);
    }
}
