package com.labnexus.dto;

import java.time.Instant;

public class SampleMovementDtos {
    public record CreateMovementRequest(Long sampleId, String fromLocation, String toLocation, String notes) {}
    public record MovementResponse(Long id, Long sampleId, String fromLocation, String toLocation, Instant movedAt, String notes) {}
}
