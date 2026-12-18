package com.bhoomi.job.portal.repository;

import com.bhoomi.job.portal.model.Job;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface JobRepository extends JpaRepository<Job , Long> {
}
