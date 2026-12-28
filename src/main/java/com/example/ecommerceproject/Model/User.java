package com.example.ecommerceproject.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class User {

    @NotEmpty(message = "ID cannot be empty")
    private String id;

    @NotEmpty(message = "Username should be not empty")
    @Size(min = 6, message = "Username length should be more than 5")
    private String username;

    @NotEmpty(message = "Password cannot be empty")
    @Size(min = 7, message = "Password length should be more than 6")
    @Pattern(regexp = "^(?=.*[a-zA-Z])(?=.*[0-9]).+$", message = "Password must have characters and digits")
    private String password;

    @Email
    @NotEmpty(message = "Email should be not Empty")
    private String email;

    @NotEmpty(message = "Role cannot be empty")
    @Pattern(regexp = "^(Admin|Customer)$", message = "Role must be Admin or Customer")
    private String role;

    @NotNull(message = "Balance cannot be empty")
    @Positive
    private int balance;
}
