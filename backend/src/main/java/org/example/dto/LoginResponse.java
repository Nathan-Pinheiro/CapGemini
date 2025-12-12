package org.example.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import javax.management.ConstructorParameters;

/**
 * Data Transfer Object (DTO) for the successful login response.
 * Contains the generated JSON Web Token (JWT) and user details.
 */
@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class LoginResponse
{
    public LoginResponse(String token)
    {
        this.token = token;
    }

    private String token;
    private String type = "Bearer";
    private Long id = null;
    private String username = null;
    private String email = null;
}
