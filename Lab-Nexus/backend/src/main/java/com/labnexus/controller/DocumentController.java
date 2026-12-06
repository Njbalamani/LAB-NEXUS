package com.labnexus.controller;

import com.labnexus.dto.DocumentDtos;
import com.labnexus.service.DocumentService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/documents")
public class DocumentController {
    private final DocumentService service;

    public DocumentController(DocumentService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<DocumentDtos.DocumentResponse>> list() {
        return ResponseEntity.ok(service.list());
    }

    @PostMapping
    public ResponseEntity<DocumentDtos.DocumentResponse> create(@RequestBody DocumentDtos.CreateDocumentRequest req) {
        return ResponseEntity.ok(service.create(req));
    }
}
