package com.bhoomi.job.portal.dto;

import com.bhoomi.job.portal.model.Role;

public record RegisterRequest(String name, String email, String password, Role role ) {
}
