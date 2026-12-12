package com.example.studentapi;

import jakarta.validation.constraints.*;

public record Student(
        @NotNull @Positive Long id,
        @NotBlank String name,
        @NotBlank @Email String email,
        @NotBlank String department,
        @NotBlank String semester
) {}
