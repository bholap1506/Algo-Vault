package com.algovault.service;

import com.algovault.dto.ProgressAnalyticsDTO;
import com.algovault.entity.Algorithm;
import com.algovault.entity.Submission;
import com.algovault.entity.User;
import com.algovault.repository.SubmissionRepository;
import com.algovault.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@Slf4j
public class AnalyticsService {
    private final SubmissionRepository submissionRepository;
    private final UserRepository userRepository;

    public AnalyticsService(SubmissionRepository submissionRepository, UserRepository userRepository) {
        this.submissionRepository = submissionRepository;
        this.userRepository = userRepository;
    }

    public ProgressAnalyticsDTO generateProgressAnalytics(Long userId) {
        log.debug("Generating analytics for user: {}", userId);
        
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        long totalSubmissions = submissionRepository.countByUserAndStatus(user, Submission.SubmissionStatus.ACCEPTED)
                + submissionRepository.countByUserAndStatus(user, Submission.SubmissionStatus.PENDING)
                + submissionRepository.countByUserAndStatus(user, Submission.SubmissionStatus.REJECTED)
                + submissionRepository.countByUserAndStatus(user, Submission.SubmissionStatus.REVIEWING);

        long acceptedSubmissions = submissionRepository.countAcceptedSubmissionsByUser(user);
        long uniqueProblems = submissionRepository.countUniqueProblems(user);
        
        double completionRate = totalSubmissions > 0 ? 
                (double) acceptedSubmissions / totalSubmissions * 100 : 0.0;

        Map<String, Long> difficultyDistribution = getDifficultyDistribution(user);
        Map<String, Long> categoryBreakdown = getCategoryBreakdown(user);

        return ProgressAnalyticsDTO.builder()
                .userId(userId)
                .username(user.getUsername())
                .totalSubmissions(totalSubmissions)
                .acceptedSubmissions(acceptedSubmissions)
                .totalProblems(uniqueProblems)
                .completionRate(completionRate)
                .difficultyDistribution(difficultyDistribution)
                .categoryBreakdown(categoryBreakdown)
                .build();
    }

    private Map<String, Long> getDifficultyDistribution(User user) {
        Map<String, Long> distribution = new HashMap<>();
        List<Object[]> results = submissionRepository.getAcceptedSubmissionsByDifficulty(user);
        
        for (Object[] result : results) {
            Algorithm.Difficulty difficulty = (Algorithm.Difficulty) result[0];
            Long count = ((Number) result[1]).longValue();
            distribution.put(difficulty.toString(), count);
        }
        
        return distribution;
    }

    private Map<String, Long> getCategoryBreakdown(User user) {
        List<Submission> submissions = submissionRepository.findByUserAndStatus(user, Submission.SubmissionStatus.ACCEPTED);
        
        return submissions.stream()
                .map(s -> s.getAlgorithm().getCategory())
                .collect(Collectors.groupingBy(
                        category -> category,
                        Collectors.counting()
                ));
    }
}
