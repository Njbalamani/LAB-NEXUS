package com.labnexus.controller;

import com.labnexus.dto.NotificationDtos;
import com.labnexus.service.NotificationService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {
    private final NotificationService service;

    public NotificationController(NotificationService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<NotificationDtos.NotificationResponse>> listByUser(@RequestParam Long userId) {
        return ResponseEntity.ok(service.listByUser(userId));
    }

    @PostMapping
    public ResponseEntity<NotificationDtos.NotificationResponse> create(@RequestBody NotificationDtos.CreateNotificationRequest req) {
        return ResponseEntity.ok(service.create(req));
    }
}
