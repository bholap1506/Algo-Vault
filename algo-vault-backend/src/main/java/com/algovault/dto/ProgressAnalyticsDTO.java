package com.algovault.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProgressAnalyticsDTO {
    private Long userId;
    private String username;
    private Long totalSubmissions;
    private Long acceptedSubmissions;
    private Long totalProblems;
    private Double completionRate;
    private Map<String, Long> difficultyDistribution;
    private Map<String, Long> categoryBreakdown;
    private Long currentStreak;
    private Long longestStreak;
}
