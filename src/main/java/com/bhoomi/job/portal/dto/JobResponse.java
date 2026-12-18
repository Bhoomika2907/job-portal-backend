package com.bhoomi.job.portal.dto;


import java.time.LocalDateTime;

public record JobResponse(Long id, String company, String title , String location,
                          Integer minExperienceYears, String skills, String description, LocalDateTime postedAt) {
}
