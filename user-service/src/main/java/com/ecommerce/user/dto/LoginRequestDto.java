package com.ecommerce.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginRequestDto {

    @Email(message = "Valid Email Required")
    @NotBlank(message = "Email Required")
    private String email;
    @NotBlank(message = "Password Required")
    private String password;
}
