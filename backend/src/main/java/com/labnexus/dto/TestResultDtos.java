package com.labnexus.dto;

public class TestResultDtos {
    public record CreateTestResultRequest(
            Long experimentId,
            String parameterName,
            String measuredValue,
            String unit,
            String acceptableRange,
            String notes
    ) {}
    public record TestResultResponse(
            Long id,
            Long experimentId,
            String parameterName,
            String measuredValue,
            String unit,
            boolean outOfRange,
            boolean verified,
            boolean approved
    ) {}
}
