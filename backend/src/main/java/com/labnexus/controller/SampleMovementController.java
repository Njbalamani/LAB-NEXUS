package com.labnexus.controller;

import com.labnexus.dto.SampleMovementDtos;
import com.labnexus.service.SampleMovementService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/sample-movements")
public class SampleMovementController {
    private final SampleMovementService movementService;

    public SampleMovementController(SampleMovementService movementService) {
        this.movementService = movementService;
    }

    @GetMapping
    public ResponseEntity<List<SampleMovementDtos.MovementResponse>> listBySample(@RequestParam Long sampleId) {
        return ResponseEntity.ok(movementService.listBySample(sampleId));
    }

    @PostMapping
    public ResponseEntity<SampleMovementDtos.MovementResponse> create(@RequestBody SampleMovementDtos.CreateMovementRequest req) {
        return ResponseEntity.ok(movementService.create(req));
    }
}
