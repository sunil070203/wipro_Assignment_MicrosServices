package com.sunil.notify.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String message;
    private String recipient;
    private String status;

    public Notification() {}

    public Notification(String message, String recipient, String status) {
        this.message = message;
        this.recipient = recipient;
        this.status = status;
    }

    
}
