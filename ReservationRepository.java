package com.example.notification_service.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(columnDefinition = "varchar(36)")
    private String id;

    private String reservationId;
    private String message;
    private String canal;  // SMS, EMAIL, WHATSAPP
    private String statut; // ENVOYEE, ECHEC
}
