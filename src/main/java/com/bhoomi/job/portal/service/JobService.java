package com.bhoomi.job.portal.service;

import com.bhoomi.job.portal.dto.CreateJobRequest;
import com.bhoomi.job.portal.dto.JobResponse;
import com.bhoomi.job.portal.model.Job;
import com.bhoomi.job.portal.repository.JobRepository;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class JobService {
    private final JobRepository jobRepository;

    public JobService(JobRepository jobRepository){
        this.jobRepository = jobRepository;
    }
    public List<JobResponse> getAllJobs() {
        return jobRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public JobResponse getJobById(Long id) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found with id: " + id));
        return toResponse(job);
    }

    public JobResponse createJob(CreateJobRequest request) {
        Job job = new Job(
                null,
                request.company(),
                request.title(),
                request.location(),
                request.minExperienceYears(),
                request.skills(),
                request.description(),
                LocalDateTime.now()
        );
        Job saved = jobRepository.save(job);
        return toResponse(saved);
    }

    private JobResponse toResponse(Job job) {
        return new JobResponse(job.getId(), job.getTitle(), job.getCompany(), job.getLocation(),
                job.getMinExperienceYears(), job.getSkills(), job.getDescription(), job.getPostedAt());

    }
}

