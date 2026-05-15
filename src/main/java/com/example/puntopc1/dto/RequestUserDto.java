package com.example.puntopc1.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import org.hibernate.validator.constraints.Length;

public class RequestUserDto {
    @NotNull
    @NotEmpty
    private String username;

    @NotNull
    @NotEmpty
    @Email
    private String email;

    @NotNull
    @NotEmpty
    @Pattern(regexp = "^[A-Z].+")
    private String firstName;

    @NotNull
    @NotEmpty
    @Pattern(regexp = "^[A-Z].+")
    private String lastName;

    @NotNull
    @NotEmpty
    @Length(min = 8)
    private String password;
}