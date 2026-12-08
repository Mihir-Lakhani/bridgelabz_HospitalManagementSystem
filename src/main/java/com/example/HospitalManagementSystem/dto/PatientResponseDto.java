/*
 * Holds the patient details returned by the API.
 */

package com.example.HospitalManagementSystem.dto;

import com.example.HospitalManagementSystem.enums.Gender;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
// Holds the patient details returned by the API.
public class PatientResponseDto {

    private Long id;

    private String name;

    private Integer age;

    private Gender gender;

    private String disease;

    private String address;

    private String phoneNumber;
}
