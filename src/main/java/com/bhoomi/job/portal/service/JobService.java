package com.bhoomi.job.portal.service;

import com.bhoomi.job.portal.model.Job;
import com.bhoomi.job.portal.repository.JobRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class JobService {
    private final JobRepository jobRepository;

    public JobService(JobRepository jobRepository){
        this.jobRepository = jobRepository;
    }
    public List<Job> getAllJobs(){
        return jobRepository.findAll();
    }
    public Job getJobById(Long id) {
        Job job = jobRepository.findById(id);

        if (job == null) {
            throw new RuntimeException("Job not found with id: " + id);
        }
        return job;
    }

    public Job createJob(Job job) {
        if (job.getMinExperienceYears() != null && job.getMinExperienceYears() < 0) {
            throw new IllegalArgumentException("Experience cannot be negative");
        }
        return jobRepository.save(job);
    }
}

