package com.wipro.notification.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.wipro.notification.event.NotificationEvent;
import com.wipro.notification.service.NotificationService;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {
    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping
    public ResponseEntity<String> sendNotification(@RequestBody NotificationEvent event) {
        notificationService.sendNotification(event);
        return ResponseEntity.ok("Notification sent successfully");
    }
}