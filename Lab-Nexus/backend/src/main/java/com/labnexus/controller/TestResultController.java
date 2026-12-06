package com.labnexus.controller;

import com.labnexus.dto.TestResultDtos;
import com.labnexus.service.TestResultService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test-results")
public class TestResultController {
    private final TestResultService testResultService;

    public TestResultController(TestResultService testResultService) {
        this.testResultService = testResultService;
    }

    @GetMapping
    public ResponseEntity<List<TestResultDtos.TestResultResponse>> listByExperiment(@RequestParam Long experimentId) {
        return ResponseEntity.ok(testResultService.listByExperiment(experimentId));
    }

    @PostMapping
    public ResponseEntity<TestResultDtos.TestResultResponse> create(@RequestBody TestResultDtos.CreateTestResultRequest req) {
        return ResponseEntity.ok(testResultService.create(req));
    }
}
