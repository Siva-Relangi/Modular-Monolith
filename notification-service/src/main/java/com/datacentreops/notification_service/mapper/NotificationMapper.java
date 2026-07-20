package com.datacentreops.notification_service.mapper;

import com.datacentreops.notification_service.dto.*;
import com.datacentreops.notification_service.entity.Notification;
import com.datacentreops.notification_service.entity.NotificationStatus;
import java.time.LocalDateTime;

public class NotificationMapper {
    
    public static Notification toEntity(NotificationRequestDTO dto) {
        Notification entity = new Notification();
        entity.setUserId(dto.getUserId());
        entity.setMessage(dto.getMessage());
        entity.setCategory(dto.getCategory());
        entity.setStatus(NotificationStatus.UNREAD);
        entity.setCreatedDate(LocalDateTime.now());
        return entity;
    }

    public static NotificationResponseDTO toDTO(Notification entity) {

        NotificationResponseDTO dto = new NotificationResponseDTO();

        dto.setNotificationId(entity.getNotificationId());
        dto.setUserId(entity.getUserId());
        dto.setMessage(entity.getMessage());
        dto.setCategory(entity.getCategory());
        dto.setStatus(entity.getStatus());
        dto.setCreatedDate(entity.getCreatedDate());

        return dto;
    }
}