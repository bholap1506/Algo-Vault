package com.algovault.controller;

import com.algovault.dto.ProgressAnalyticsDTO;
import com.algovault.service.AnalyticsService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/analytics")
@Slf4j
@CrossOrigin(origins = "*")
public class AnalyticsController {
    private final AnalyticsService analyticsService;

    public AnalyticsController(AnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }

    @GetMapping("/progress/{userId}")
    public ResponseEntity<ProgressAnalyticsDTO> getProgressAnalytics(@PathVariable Long userId) {
        log.info("Fetching analytics for user: {}", userId);
        ProgressAnalyticsDTO analytics = analyticsService.generateProgressAnalytics(userId);
        return ResponseEntity.ok(analytics);
    }
}
