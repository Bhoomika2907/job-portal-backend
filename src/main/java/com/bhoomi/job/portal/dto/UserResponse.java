package com.bhoomi.job.portal.dto;

import com.bhoomi.job.portal.model.Role;

public record UserResponse(Long id, String name, String email, Role role) {
}
