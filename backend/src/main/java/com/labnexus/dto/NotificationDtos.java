package com.labnexus.dto;

public class NotificationDtos {
    public record CreateNotificationRequest(String title, String message, Long userId) {}
    public record NotificationResponse(Long id, String title, String message, boolean readFlag) {}
}
