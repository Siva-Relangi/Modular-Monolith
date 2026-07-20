package com.datacentreops.notification_service.dto;

import com.datacentreops.notification_service.entity.NotificationCategory;
import com.datacentreops.notification_service.entity.NotificationStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class NotificationResponseDTO {

    private Long notificationId;
    private Long userId;
    private String message;
    private NotificationCategory category;
    private NotificationStatus status;
    private LocalDateTime createdDate;
}