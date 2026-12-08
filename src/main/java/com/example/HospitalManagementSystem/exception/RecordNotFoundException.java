/*
 * Reports that a requested record was not found.
 */

package com.example.HospitalManagementSystem.exception;


public class RecordNotFoundException extends RuntimeException{

    // Pass the missing-record message to the exception.
    public RecordNotFoundException(String message){
        super(message);
    }
}
