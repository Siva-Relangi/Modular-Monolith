package com.datacentreops.notification.client;

import com.datacentreops.notification.dto.NotificationRequestDTO;
import com.datacentreops.notification.dto.NotificationResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "notification-service")
public interface NotificationFeignClient {

    @PostMapping("/api/notifications")
    NotificationResponseDTO createNotification(
            @RequestBody NotificationRequestDTO request);
}