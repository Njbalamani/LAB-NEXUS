package com.labnexus.service;

import com.labnexus.dto.SampleMovementDtos;
import com.labnexus.entity.Sample;
import com.labnexus.entity.SampleMovement;
import com.labnexus.repository.SampleMovementRepository;
import com.labnexus.repository.SampleRepository;
import java.time.Instant;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SampleMovementService {
    private final SampleMovementRepository movementRepository;
    private final SampleRepository sampleRepository;

    public SampleMovementService(SampleMovementRepository movementRepository, SampleRepository sampleRepository) {
        this.movementRepository = movementRepository;
        this.sampleRepository = sampleRepository;
    }

    @Transactional
    public SampleMovementDtos.MovementResponse create(SampleMovementDtos.CreateMovementRequest req) {
        Sample sample = sampleRepository.findById(req.sampleId()).orElseThrow();
        SampleMovement m = new SampleMovement();
        m.setSample(sample);
        m.setFromLocation(req.fromLocation());
        m.setToLocation(req.toLocation());
        m.setNotes(req.notes());
        m.setMovedAt(Instant.now());
        SampleMovement saved = movementRepository.save(m);
        // Optionally update sample storage location
        if (req.toLocation() != null && !req.toLocation().isBlank()) {
            sample.setStorageLocation(req.toLocation());
            sampleRepository.save(sample);
        }
        return toResponse(saved);
    }

    public List<SampleMovementDtos.MovementResponse> listBySample(Long sampleId) {
        return movementRepository.findAll().stream()
                .filter(m -> m.getSample() != null && m.getSample().getId().equals(sampleId))
                .map(this::toResponse)
                .toList();
    }

    private SampleMovementDtos.MovementResponse toResponse(SampleMovement m) {
        return new SampleMovementDtos.MovementResponse(
                m.getId(),
                m.getSample() != null ? m.getSample().getId() : null,
                m.getFromLocation(),
                m.getToLocation(),
                m.getMovedAt(),
                m.getNotes()
        );
    }
}
