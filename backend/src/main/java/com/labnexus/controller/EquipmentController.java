package com.labnexus.controller;

import com.labnexus.dto.EquipmentDtos;
import com.labnexus.service.EquipmentService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/equipment")
public class EquipmentController {
    private final EquipmentService equipmentService;

    public EquipmentController(EquipmentService equipmentService) {
        this.equipmentService = equipmentService;
    }

    @GetMapping
    public ResponseEntity<List<EquipmentDtos.EquipmentResponse>> list() {
        return ResponseEntity.ok(equipmentService.list());
    }

    @PostMapping
    public ResponseEntity<EquipmentDtos.EquipmentResponse> create(@RequestBody EquipmentDtos.CreateEquipmentRequest req) {
        return ResponseEntity.ok(equipmentService.create(req));
    }
}
