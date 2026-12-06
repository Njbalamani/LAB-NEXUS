package com.labnexus.dto;

public class EquipmentDtos {
    public record CreateEquipmentRequest(String equipmentCode, String name, String model, String location, Long laboratoryId) {}
    public record EquipmentResponse(Long id, String equipmentCode, String name, String model, String location, String status) {}
}
