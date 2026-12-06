package com.labnexus.service;

import com.labnexus.dto.ExperimentDtos;
import com.labnexus.entity.Experiment;
import com.labnexus.entity.ExperimentStatus;
import com.labnexus.entity.Laboratory;
import com.labnexus.entity.Sample;
import com.labnexus.entity.UserAccount;
import com.labnexus.repository.ExperimentRepository;
import com.labnexus.repository.LaboratoryRepository;
import com.labnexus.repository.SampleRepository;
import com.labnexus.repository.UserRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ExperimentService {
    private final ExperimentRepository experimentRepository;
    private final SampleRepository sampleRepository;
    private final LaboratoryRepository laboratoryRepository;
    private final UserRepository userRepository;

    public ExperimentService(ExperimentRepository experimentRepository, SampleRepository sampleRepository,
                             LaboratoryRepository laboratoryRepository, UserRepository userRepository) {
        this.experimentRepository = experimentRepository;
        this.sampleRepository = sampleRepository;
        this.laboratoryRepository = laboratoryRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public ExperimentDtos.ExperimentResponse create(ExperimentDtos.CreateExperimentRequest req) {
        Experiment e = new Experiment();
        e.setTitle(req.title());
        e.setProcedure(req.procedure());
        e.setScheduledDate(req.scheduledDate());
        e.setStatus(ExperimentStatus.DRAFT);
        if (req.sampleId() != null) {
            Sample s = sampleRepository.findById(req.sampleId()).orElseThrow();
            e.setSample(s);
        }
        if (req.laboratoryId() != null) {
            Laboratory lab = laboratoryRepository.findById(req.laboratoryId()).orElseThrow();
            e.setLaboratory(lab);
        }
        if (req.assignedToId() != null) {
            UserAccount u = userRepository.findById(req.assignedToId()).orElseThrow();
            e.setAssignedTo(u);
            e.setStatus(ExperimentStatus.ASSIGNED);
        }
        Experiment saved = experimentRepository.save(e);
        return toResponse(saved);
    }

    public List<ExperimentDtos.ExperimentResponse> list() {
        return experimentRepository.findAll().stream().map(this::toResponse).toList();
    }

    private ExperimentDtos.ExperimentResponse toResponse(Experiment e) {
        return new ExperimentDtos.ExperimentResponse(
                e.getId(),
                e.getTitle(),
                e.getStatus().name(),
                e.getScheduledDate(),
                e.getSample() != null ? e.getSample().getId() : null
        );
    }
}
