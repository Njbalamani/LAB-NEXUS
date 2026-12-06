package com.labnexus.controller;

import com.labnexus.dto.QualityDtos;
import com.labnexus.service.QualityService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/quality-records")
public class QualityController {
    private final QualityService service;

    public QualityController(QualityService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<QualityDtos.QualityResponse>> list() {
        return ResponseEntity.ok(service.list());
    }

    @PostMapping
    public ResponseEntity<QualityDtos.QualityResponse> create(@RequestBody QualityDtos.CreateQualityRequest req) {
        return ResponseEntity.ok(service.create(req));
    }
}
