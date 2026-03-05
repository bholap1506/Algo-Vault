package com.algovault.dto;

import com.algovault.entity.Submission;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SubmissionDTO {
    private Long id;
    private Long userId;
    private Long algorithmId;
    private String algorithmName;
    private Submission.SubmissionStatus status;
    private String solutionCode;
    private String notes;
    private Integer timeComplexity;
    private Integer spaceComplexity;
    private LocalDateTime submittedDate;
    private LocalDateTime updatedDate;
}
