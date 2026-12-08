/*
 * Reports that a username is already in use.
 */

package com.example.HospitalManagementSystem.exception;

import java.util.*;


public class UsernameAlreadyTakenException extends RuntimeException{

    // Keep the message that explains the duplicate username.
    public UsernameAlreadyTakenException(String message){
        super(message);
    }

}
