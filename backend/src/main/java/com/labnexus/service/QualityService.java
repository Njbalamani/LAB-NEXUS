package com.labnexus.service;

import com.labnexus.dto.QualityDtos;
import com.labnexus.entity.Laboratory;
import com.labnexus.entity.QualityRecord;
import com.labnexus.repository.LaboratoryRepository;
import com.labnexus.repository.QualityRecordRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class QualityService {
    private final QualityRecordRepository repo;
    private final LaboratoryRepository labRepo;

    public QualityService(QualityRecordRepository repo, LaboratoryRepository labRepo) {
        this.repo = repo;
        this.labRepo = labRepo;
    }

    @Transactional
    public QualityDtos.QualityResponse create(QualityDtos.CreateQualityRequest req) {
        QualityRecord q = new QualityRecord();
        q.setTitle(req.title());
        q.setDescription(req.description());
        q.setSeverity(req.severity());
        q.setStatus(req.status() != null ? req.status() : "OPEN");
        if (req.laboratoryId() != null) {
            Laboratory lab = labRepo.findById(req.laboratoryId()).orElseThrow();
            q.setLaboratory(lab);
        }
        QualityRecord saved = repo.save(q);
        return new QualityDtos.QualityResponse(saved.getId(), saved.getTitle(), saved.getDescription(), saved.getSeverity(), saved.getStatus());
    }

    public List<QualityDtos.QualityResponse> list() {
        return repo.findAll().stream()
                .map(q -> new QualityDtos.QualityResponse(q.getId(), q.getTitle(), q.getDescription(), q.getSeverity(), q.getStatus()))
                .toList();
    }
}
