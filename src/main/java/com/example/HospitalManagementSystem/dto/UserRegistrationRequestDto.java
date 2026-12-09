/*
 * Holds the details needed to register a user.
 */

package com.example.HospitalManagementSystem.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import com.fasterxml.jackson.annotation.JsonAlias;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
// Holds the details needed to register a user.
public class UserRegistrationRequestDto {

    @NotBlank
    @JsonAlias("name")
    private String username;

    @NotBlank(message = "Password is required")
    @Size(
            min = 8,
            max = 64,
            message = "Password must be between 8 and 64 characters"
    )
    private String password;

    @Email
    @NotBlank
    private String email;

}
