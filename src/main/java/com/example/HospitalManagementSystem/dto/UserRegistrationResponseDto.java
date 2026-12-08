/*
 * Holds the account details returned after registration.
 */

package com.example.HospitalManagementSystem.dto;

import com.example.HospitalManagementSystem.entity.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
// Holds the account details returned after registration.
public class UserRegistrationResponseDto {

    private String username;

    private String email;

    private Set<Role> roles;

}
