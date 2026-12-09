/*
 * Sends the access token after a successful login.
 */
package com.example.HospitalManagementSystem.dto;

public record LoginResponseDto(String token, String message) {
}
