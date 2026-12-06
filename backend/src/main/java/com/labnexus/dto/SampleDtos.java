package com.labnexus.dto;

import java.time.LocalDate;

public class SampleDtos {
    public record CreateSampleRequest(
            String sampleType,
            String priority,
            String conditionNote,
            LocalDate collectionDate,
            LocalDate receivedDate,
            String storageLocation,
            Long laboratoryId
    ) {}
    public record SampleResponse(
            Long id,
            String sampleCode,
            String sampleType,
            String priority,
            String status,
            LocalDate collectionDate,
            LocalDate receivedDate,
            String storageLocation
    ) {}
}
