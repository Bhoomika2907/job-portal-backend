package com.bhoomi.job.portal.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;


public record CreateJobRequest(@NotBlank String company,@NotBlank String title ,  @NotBlank String location,
                               @Min(0) Integer minExperienceYears , String skills , String description) {
}
