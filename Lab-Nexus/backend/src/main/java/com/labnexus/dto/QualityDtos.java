package com.labnexus.dto;

public class QualityDtos {
    public record CreateQualityRequest(String title, String description, String severity, String status, Long laboratoryId) {}
    public record QualityResponse(Long id, String title, String description, String severity, String status) {}
}
