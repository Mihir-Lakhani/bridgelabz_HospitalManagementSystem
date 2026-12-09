/*
 * Lists the supported patient genders.
 */

package com.example.HospitalManagementSystem.enums;

import com.fasterxml.jackson.annotation.JsonCreator;



public enum Gender {

    MALE,
    FEMALE;

    // Find the matching value for the given text.
    @JsonCreator
    public static Gender fromString(String gender){
        if (gender == null) return null;
        for (Gender genderEnum : Gender.values()){
            if (gender.equalsIgnoreCase(genderEnum.name())){
                return genderEnum;
            }
        }

        throw new IllegalArgumentException("Gender must be MALE or FEMALE");
    }

}
