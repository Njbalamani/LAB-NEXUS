package com.labnexus.service;

import com.labnexus.dto.SampleDtos;
import com.labnexus.entity.Laboratory;
import com.labnexus.entity.Sample;
import com.labnexus.entity.SampleStatus;
import com.labnexus.repository.LaboratoryRepository;
import com.labnexus.repository.SampleRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SampleService {
    private final SampleRepository sampleRepository;
    private final LaboratoryRepository laboratoryRepository;

    public SampleService(SampleRepository sampleRepository, LaboratoryRepository laboratoryRepository) {
        this.sampleRepository = sampleRepository;
        this.laboratoryRepository = laboratoryRepository;
    }

    @Transactional
    public SampleDtos.SampleResponse create(SampleDtos.CreateSampleRequest req) {
        Laboratory lab = laboratoryRepository.findById(req.laboratoryId()).orElseThrow();
        Sample s = new Sample();
        s.setSampleCode("LNX-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        s.setSampleType(req.sampleType());
        s.setPriority(req.priority());
        s.setConditionNote(req.conditionNote());
        s.setCollectionDate(req.collectionDate());
        s.setReceivedDate(req.receivedDate());
        s.setStorageLocation(req.storageLocation());
        s.setStatus(SampleStatus.REGISTERED);
        s.setBarcodeValue("BC-" + s.getSampleCode());
        s.setQrValue("QR-" + s.getSampleCode());
        s.setLaboratory(lab);
        Sample saved = sampleRepository.save(s);
        return toResponse(saved);
    }

    public List<SampleDtos.SampleResponse> list() {
        return sampleRepository.findAll().stream().map(this::toResponse).toList();
    }

    private SampleDtos.SampleResponse toResponse(Sample s) {
        return new SampleDtos.SampleResponse(
                s.getId(), s.getSampleCode(), s.getSampleType(), s.getPriority(),
                s.getStatus().name(), s.getCollectionDate(), s.getReceivedDate(), s.getStorageLocation()
        );
    }
}
