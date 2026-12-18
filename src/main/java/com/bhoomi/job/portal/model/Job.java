package com.bhoomi.job.portal.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "jobs")
public class Job {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String company;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String location;

    private Integer minExperienceYears;

    private String skills;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private LocalDateTime postedAt;

    protected Job(){}

    public Job(Long id, String company, String title , String location,
               Integer minExperienceYears , String skills , String description,LocalDateTime postedAt) {
        this.id = id;
        this.company = company;
        this.title = title;
        this.location = location;
        this.minExperienceYears = minExperienceYears;
        this.skills = skills;
        this.description = description;
        this.postedAt = postedAt;

    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getCompany() {
        return company;
    }

    public String getLocation() {
        return location;
    }

    public Integer getMinExperienceYears() {
        return minExperienceYears;
    }

    public String getSkills() {
        return skills;
    }

    public String getDescription() {
        return description;
    }

    public LocalDateTime getPostedAt() {
        return postedAt;
    }
}
