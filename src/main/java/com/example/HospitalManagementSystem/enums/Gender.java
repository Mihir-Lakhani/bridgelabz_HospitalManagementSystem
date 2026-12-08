/*
 * Lists the supported patient genders.
 */

package com.example.HospitalManagementSystem.enums;



public enum Gender {

    MALE,
    FEMALE;

    // Find the matching value for the given text.
    public Gender fromString(String gender){
        for (Gender genderEnum : Gender.values()){
            if (gender.equalsIgnoreCase(genderEnum.name())){
                return genderEnum;
            }
        }

        return null;
    }

}
