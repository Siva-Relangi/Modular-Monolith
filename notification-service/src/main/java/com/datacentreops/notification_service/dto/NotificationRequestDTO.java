package com.datacentreops.notification_service.dto;

import com.datacentreops.notification_service.entity.NotificationCategory;
import lombok.Data;

@Data
public class NotificationRequestDTO {

    private Long userId;

    private String message;

    private NotificationCategory category;
}
