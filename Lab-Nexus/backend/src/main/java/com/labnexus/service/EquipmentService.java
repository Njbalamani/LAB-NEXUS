package com.labnexus.service;

import com.labnexus.dto.EquipmentDtos;
import com.labnexus.entity.Equipment;
import com.labnexus.entity.Laboratory;
import com.labnexus.repository.EquipmentRepository;
import com.labnexus.repository.LaboratoryRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EquipmentService {
    private final EquipmentRepository equipmentRepository;
    private final LaboratoryRepository laboratoryRepository;

    public EquipmentService(EquipmentRepository equipmentRepository, LaboratoryRepository laboratoryRepository) {
        this.equipmentRepository = equipmentRepository;
        this.laboratoryRepository = laboratoryRepository;
    }

    @Transactional
    public EquipmentDtos.EquipmentResponse create(EquipmentDtos.CreateEquipmentRequest req) {
        Equipment e = new Equipment();
        e.setEquipmentCode(req.equipmentCode());
        e.setName(req.name());
        e.setModel(req.model());
        e.setLocation(req.location());
        if (req.laboratoryId() != null) {
            Laboratory lab = laboratoryRepository.findById(req.laboratoryId()).orElseThrow();
            e.setLaboratory(lab);
        }
        Equipment saved = equipmentRepository.save(e);
        return toResponse(saved);
    }

    public List<EquipmentDtos.EquipmentResponse> list() {
        return equipmentRepository.findAll().stream().map(this::toResponse).toList();
    }

    private EquipmentDtos.EquipmentResponse toResponse(Equipment e) {
        return new EquipmentDtos.EquipmentResponse(e.getId(), e.getEquipmentCode(), e.getName(), e.getModel(), e.getLocation(), e.getStatus().name());
    }
}
