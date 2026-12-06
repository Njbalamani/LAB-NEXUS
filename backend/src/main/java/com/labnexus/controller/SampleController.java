package com.labnexus.controller;

import com.labnexus.dto.SampleDtos;
import com.labnexus.service.SampleService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/samples")
public class SampleController {
    private final SampleService sampleService;

    public SampleController(SampleService sampleService) {
        this.sampleService = sampleService;
    }

    @GetMapping
    public ResponseEntity<List<SampleDtos.SampleResponse>> list() {
        return ResponseEntity.ok(sampleService.list());
    }

    @PostMapping
    public ResponseEntity<SampleDtos.SampleResponse> create(@RequestBody SampleDtos.CreateSampleRequest req) {
        return ResponseEntity.ok(sampleService.create(req));
    }
}
