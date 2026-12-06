package com.labnexus.dto;

public class DocumentDtos {
    public record CreateDocumentRequest(String fileName, String fileType, String storagePath, String description, Long laboratoryId) {}
    public record DocumentResponse(Long id, String fileName, String fileType, String storagePath, String description) {}
}
