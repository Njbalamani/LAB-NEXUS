package com.labnexus.dto;

import java.time.LocalDate;

public class ExperimentDtos {
    public record CreateExperimentRequest(
            String title,
            String procedure,
            LocalDate scheduledDate,
            Long sampleId,
            Long laboratoryId,
            Long assignedToId
    ) {}
    public record ExperimentResponse(
            Long id,
            String title,
            String status,
            LocalDate scheduledDate,
            Long sampleId
    ) {}
}
