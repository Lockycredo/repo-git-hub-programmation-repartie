package com.example.notification_service.controller;

import com.example.notification_service.dto.DemandeNotification;
import com.example.notification_service.model.Notification;
import com.example.notification_service.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationControleur {

    private final NotificationService service;

    @PostMapping("/envoyer")
    public Notification envoyer(@RequestBody DemandeNotification demande) {
        return service.envoyer(demande);
    }
}
