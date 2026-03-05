package com.algovault.service;

import com.algovault.dto.SubmissionDTO;
import com.algovault.entity.Algorithm;
import com.algovault.entity.Submission;
import com.algovault.entity.User;
import com.algovault.repository.AlgorithmRepository;
import com.algovault.repository.SubmissionRepository;
import com.algovault.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@Transactional
public class SubmissionService {
    private final SubmissionRepository submissionRepository;
    private final UserRepository userRepository;
    private final AlgorithmRepository algorithmRepository;

    public SubmissionService(SubmissionRepository submissionRepository, UserRepository userRepository, AlgorithmRepository algorithmRepository) {
        this.submissionRepository = submissionRepository;
        this.userRepository = userRepository;
        this.algorithmRepository = algorithmRepository;
    }

    public SubmissionDTO submitSolution(Long userId, Long algorithmId, String solutionCode, Integer timeComplexity, Integer spaceComplexity, String notes) {
        log.info("Submitting solution for user {} and algorithm {}", userId, algorithmId);
        
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        
        Algorithm algorithm = algorithmRepository.findById(algorithmId)
                .orElseThrow(() -> new IllegalArgumentException("Algorithm not found"));
        
        Submission submission = Submission.builder()
                .user(user)
                .algorithm(algorithm)
                .solutionCode(solutionCode)
                .timeComplexity(timeComplexity)
                .spaceComplexity(spaceComplexity)
                .notes(notes)
                .status(Submission.SubmissionStatus.PENDING)
                .build();
        
        Submission savedSubmission = submissionRepository.save(submission);
        log.info("Submission saved with ID: {}", savedSubmission.getId());
        
        return convertToDTO(savedSubmission);
    }

    public SubmissionDTO getSubmission(Long submissionId) {
        Submission submission = submissionRepository.findById(submissionId)
                .orElseThrow(() -> new IllegalArgumentException("Submission not found"));
        return convertToDTO(submission);
    }

    public List<SubmissionDTO> getUserSubmissions(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        return submissionRepository.findByUser(user)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public SubmissionDTO updateSubmissionStatus(Long submissionId, String status) {
        Submission submission = submissionRepository.findById(submissionId)
                .orElseThrow(() -> new IllegalArgumentException("Submission not found"));
        submission.setStatus(Submission.SubmissionStatus.valueOf(status));
        Submission updated = submissionRepository.save(submission);
        return convertToDTO(updated);
    }

    private SubmissionDTO convertToDTO(Submission submission) {
        return SubmissionDTO.builder()
                .id(submission.getId())
                .userId(submission.getUser().getId())
                .algorithmId(submission.getAlgorithm().getId())
                .algorithmName(submission.getAlgorithm().getName())
                .status(submission.getStatus())
                .solutionCode(submission.getSolutionCode())
                .notes(submission.getNotes())
                .timeComplexity(submission.getTimeComplexity())
                .spaceComplexity(submission.getSpaceComplexity())
                .submittedDate(submission.getSubmittedDate())
                .updatedDate(submission.getUpdatedDate())
                .build();
    }
}
