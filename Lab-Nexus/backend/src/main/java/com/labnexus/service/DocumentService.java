package com.labnexus.service;

import com.labnexus.dto.DocumentDtos;
import com.labnexus.entity.LabDocument;
import com.labnexus.entity.Laboratory;
import com.labnexus.repository.LabDocumentRepository;
import com.labnexus.repository.LaboratoryRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DocumentService {
    private final LabDocumentRepository repo;
    private final LaboratoryRepository labRepo;

    public DocumentService(LabDocumentRepository repo, LaboratoryRepository labRepo) {
        this.repo = repo;
        this.labRepo = labRepo;
    }

    @Transactional
    public DocumentDtos.DocumentResponse create(DocumentDtos.CreateDocumentRequest req) {
        LabDocument d = new LabDocument();
        d.setFileName(req.fileName());
        d.setFileType(req.fileType());
        d.setStoragePath(req.storagePath());
        d.setDescription(req.description());
        if (req.laboratoryId() != null) {
            Laboratory lab = labRepo.findById(req.laboratoryId()).orElseThrow();
            d.setLaboratory(lab);
        }
        LabDocument saved = repo.save(d);
        return new DocumentDtos.DocumentResponse(saved.getId(), saved.getFileName(), saved.getFileType(), saved.getStoragePath(), saved.getDescription());
    }

    public List<DocumentDtos.DocumentResponse> list() {
        return repo.findAll().stream()
                .map(d -> new DocumentDtos.DocumentResponse(d.getId(), d.getFileName(), d.getFileType(), d.getStoragePath(), d.getDescription()))
                .toList();
    }
}
