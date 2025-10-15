package com.ai.resumeanalyticsservice.repository;

import com.ai.resumeanalyticsservice.model.Resume;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ResumeRepository extends JpaRepository<Resume, Long> {
}
