package com.bhoomi.job.portal.model;

public class Job {
    private Long id;
    private String company;
    private String title;
    private String location;
    private Integer minExperienceYears;

    public Job(Long id, String company, String title , String location, Integer minExperienceYears) {
        this.id = id;
        this.company = company;
        this.title = title;
        this.location = location;
        this.minExperienceYears = minExperienceYears;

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
}
