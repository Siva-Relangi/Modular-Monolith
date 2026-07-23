package com.datacentreops.notification.dto;

import com.datacentreops.notification.enums.NotificationCategory;
import lombok.Data;

@Data
public class NotificationRequestDTO {

    private Long userId;

    private String message;

    private NotificationCategory category;
}
