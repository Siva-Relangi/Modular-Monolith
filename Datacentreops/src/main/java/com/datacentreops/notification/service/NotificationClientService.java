package com.datacentreops.notification.service;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.datacentreops.notification.client.NotificationFeignClient;
import com.datacentreops.notification.dto.NotificationRequestDTO;


@Service
public class NotificationClientService {

    private final NotificationFeignClient notificationFeignClient;

    private static final Logger logger = LoggerFactory.getLogger(NotificationClientService.class);

    public NotificationClientService(NotificationFeignClient notificationFeignClient) {
        this.notificationFeignClient = notificationFeignClient;
    }

    @CircuitBreaker(name = "notificationService", fallbackMethod = "notificationFallback")
    public void sendNotification(NotificationRequestDTO request){
        notificationFeignClient.createNotification(request);
    }

    public void notificationFallback(NotificationRequestDTO request, Exception ex){
        logger.error("Notification Service unavailable. Notification skipped. Reason: {}", ex.getMessage());
    }

}