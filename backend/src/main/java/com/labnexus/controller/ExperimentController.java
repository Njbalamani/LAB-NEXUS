package com.labnexus.controller;

import com.labnexus.dto.ExperimentDtos;
import com.labnexus.service.ExperimentService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/experiments")
public class ExperimentController {
    private final ExperimentService experimentService;

    public ExperimentController(ExperimentService experimentService) {
        this.experimentService = experimentService;
    }

    @GetMapping
    public ResponseEntity<List<ExperimentDtos.ExperimentResponse>> list() {
        return ResponseEntity.ok(experimentService.list());
    }

    @PostMapping
    public ResponseEntity<ExperimentDtos.ExperimentResponse> create(@RequestBody ExperimentDtos.CreateExperimentRequest req) {
        return ResponseEntity.ok(experimentService.create(req));
    }
}
