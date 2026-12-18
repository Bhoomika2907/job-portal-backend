package com.bhoomi.job.portal.dto;

import com.bhoomi.job.portal.model.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RegisterRequest(@NotBlank String name, @NotBlank @Email String email,
                              @NotBlank @Size(min = 8) String password, @NotNull Role role ) {
}
