package com.datacentreops.notification.dto;

import com.datacentreops.notification.enums.NotificationStatus;
import com.datacentreops.notification.enums.NotificationCategory;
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