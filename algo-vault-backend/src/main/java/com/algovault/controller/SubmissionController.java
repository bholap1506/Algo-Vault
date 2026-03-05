package com.algovault.controller;

import com.algovault.dto.SubmissionDTO;
import com.algovault.service.SubmissionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/submissions")
@Slf4j
@CrossOrigin(origins = "*")
public class SubmissionController {
    private final SubmissionService submissionService;

    public SubmissionController(SubmissionService submissionService) {
        this.submissionService = submissionService;
    }

    @PostMapping("/submit")
    public ResponseEntity<SubmissionDTO> submitSolution(
            @RequestBody Map<String, Object> request) {
        log.info("Received submission request");
        
        Long userId = Long.valueOf(request.get("userId").toString());
        Long algorithmId = Long.valueOf(request.get("algorithmId").toString());
        String solutionCode = (String) request.get("solutionCode");
        Integer timeComplexity = Integer.valueOf(request.get("timeComplexity").toString());
        Integer spaceComplexity = Integer.valueOf(request.get("spaceComplexity").toString());
        String notes = (String) request.get("notes");
        
        SubmissionDTO submission = submissionService.submitSolution(
                userId, algorithmId, solutionCode, timeComplexity, spaceComplexity, notes);
        
        return ResponseEntity.status(HttpStatus.CREATED).body(submission);
    }

    @GetMapping("/{submissionId}")
    public ResponseEntity<SubmissionDTO> getSubmission(@PathVariable Long submissionId) {
        log.info("Fetching submission: {}", submissionId);
        SubmissionDTO submission = submissionService.getSubmission(submissionId);
        return ResponseEntity.ok(submission);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<SubmissionDTO>> getUserSubmissions(@PathVariable Long userId) {
        log.info("Fetching submissions for user: {}", userId);
        List<SubmissionDTO> submissions = submissionService.getUserSubmissions(userId);
        return ResponseEntity.ok(submissions);
    }

    @PutMapping("/{submissionId}/status")
    public ResponseEntity<SubmissionDTO> updateSubmissionStatus(
            @PathVariable Long submissionId,
            @RequestParam String status) {
        log.info("Updating submission {} status to {}", submissionId, status);
        SubmissionDTO submission = submissionService.updateSubmissionStatus(submissionId, status);
        return ResponseEntity.ok(submission);
    }
}
