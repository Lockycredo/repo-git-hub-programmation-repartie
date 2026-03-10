package com.example.notification_service.dto;

import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class DemandeNotification {
    private String reservationId;
    private String message;
    private String canal; // SMS, EMAIL, WHATSAPP
}
