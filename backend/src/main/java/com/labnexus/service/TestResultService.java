package com.labnexus.service;

import com.labnexus.dto.TestResultDtos;
import com.labnexus.entity.Experiment;
import com.labnexus.entity.TestResult;
import com.labnexus.repository.ExperimentRepository;
import com.labnexus.repository.TestResultRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TestResultService {
    private final TestResultRepository testResultRepository;
    private final ExperimentRepository experimentRepository;

    public TestResultService(TestResultRepository testResultRepository, ExperimentRepository experimentRepository) {
        this.testResultRepository = testResultRepository;
        this.experimentRepository = experimentRepository;
    }

    @Transactional
    public TestResultDtos.TestResultResponse create(TestResultDtos.CreateTestResultRequest req) {
        Experiment exp = experimentRepository.findById(req.experimentId()).orElseThrow();
        TestResult tr = new TestResult();
        tr.setExperiment(exp);
        tr.setParameterName(req.parameterName());
        tr.setMeasuredValue(req.measuredValue());
        tr.setUnit(req.unit());
        tr.setAcceptableRange(req.acceptableRange());
        tr.setNotes(req.notes());
        // Simple out-of-range check placeholder: if range provided and value numeric compare not implemented; set false for now.
        tr.setOutOfRange(false);
        TestResult saved = testResultRepository.save(tr);
        return toResponse(saved);
    }

    public List<TestResultDtos.TestResultResponse> listByExperiment(Long experimentId) {
        return testResultRepository.findByExperimentId(experimentId).stream().map(this::toResponse).toList();
    }

    private TestResultDtos.TestResultResponse toResponse(TestResult tr) {
        return new TestResultDtos.TestResultResponse(
                tr.getId(),
                tr.getExperiment().getId(),
                tr.getParameterName(),
                tr.getMeasuredValue(),
                tr.getUnit(),
                tr.isOutOfRange(),
                tr.isVerified(),
                tr.isApproved()
        );
    }
}
