package com.labnexus.controller;

import com.labnexus.repository.EquipmentRepository;
import com.labnexus.repository.ExperimentRepository;
import com.labnexus.repository.LabDocumentRepository;
import com.labnexus.repository.NotificationRepository;
import com.labnexus.repository.QualityRecordRepository;
import com.labnexus.repository.SampleRepository;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {
    private final SampleRepository sampleRepository;
    private final ExperimentRepository experimentRepository;
    private final EquipmentRepository equipmentRepository;
    private final QualityRecordRepository qualityRecordRepository;
    private final LabDocumentRepository labDocumentRepository;
    private final NotificationRepository notificationRepository;

    public DashboardController(SampleRepository sampleRepository, ExperimentRepository experimentRepository,
                               EquipmentRepository equipmentRepository, QualityRecordRepository qualityRecordRepository,
                               LabDocumentRepository labDocumentRepository, NotificationRepository notificationRepository) {
        this.sampleRepository = sampleRepository;
        this.experimentRepository = experimentRepository;
        this.equipmentRepository = equipmentRepository;
        this.qualityRecordRepository = qualityRecordRepository;
        this.labDocumentRepository = labDocumentRepository;
        this.notificationRepository = notificationRepository;
    }

    @GetMapping("/summary")
    public ResponseEntity<Map<String, Long>> summary() {
        return ResponseEntity.ok(Map.of(
                "totalSamples", sampleRepository.count(),
                "totalExperiments", experimentRepository.count(),
                "totalEquipment", equipmentRepository.count(),
                "totalQualityRecords", qualityRecordRepository.count(),
                "totalDocuments", labDocumentRepository.count(),
                "totalNotifications", notificationRepository.count()
        ));
    }
}
