package com.bhoomi.job.portal.repository;

import com.bhoomi.job.portal.model.Job;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class JobRepository {
    private final List<Job> jobs = new ArrayList<>();
    private long nextId = 1;

    public List<Job> findAll() {
        return jobs;
    }
    public Job save(Job job){
        Job saved = new Job(
                nextId,
                job.getCompany(),
                job.getTitle(),
                job.getLocation(),
                job.getMinExperienceYears()
        );
        nextId++;
        jobs.add(saved);
        return saved;
    }
    public Job findById(Long id){
        for (Job job : jobs) {
            if (job.getId().equals(id)) {
                return job;
            }
        }
        return null;
    }

}
