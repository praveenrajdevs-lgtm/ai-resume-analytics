package com.ai.resumeanalyticsservice.service;

import com.ai.resumeanalyticsservice.model.Resume;
import com.ai.resumeanalyticsservice.repository.ResumeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AnalyticsService {

    private final ResumeRepository resumeRepository;

    public Map<String, Object> getAnalytics() {
        List<Resume> resumes = resumeRepository.findAll();

        double averageScore = resumes.stream()
                .filter(r -> r.getMatchScore() != null)
                .mapToInt(Resume::getMatchScore)
                .average()
                .orElse(0);

        List<String> feedbacks = resumes.stream()
                .map(Resume::getAiFeedback)
                .filter(Objects::nonNull)
                .collect(Collectors.toList());

        // Find most common missing skills
        List<String> missingSkills = feedbacks.stream()
                .flatMap(f -> Arrays.stream(f.split("\\s+")))
                .filter(word -> word.equalsIgnoreCase("missing") || word.equalsIgnoreCase("improvement"))
                .limit(10)
                .collect(Collectors.toList());

        Map<String, Object> stats = new LinkedHashMap<>();
        stats.put("totalResumes", resumes.size());
        stats.put("averageScore", averageScore);
        stats.put("sampleMissingSkills", missingSkills);

        return stats;
    }
}
