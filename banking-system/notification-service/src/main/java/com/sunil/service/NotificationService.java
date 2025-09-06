package com.sunil.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.sunil.notify.event.NotificationEvent;

	@Service
	public class NotificationService {
	    private final JavaMailSender mailSender;

	    public NotificationService(JavaMailSender mailSender) {
	        this.mailSender = mailSender;
	    }

	    public void sendNotification(NotificationEvent event) {
	        SimpleMailMessage message = new SimpleMailMessage();
	        message.setTo(event.getRecipientEmail());
	        message.setSubject("Banking Notification: " + event.getType());
	        message.setText("Event: " + event.getType() + "\nAccount ID: " + event.getAccountId() + "\nDetails: " + event.getDetails());
	        try {
	            mailSender.send(message);
	        } catch (Exception e) {
	            throw new RuntimeException("Failed to send notification: " + e.getMessage());
	        }
	    }

	}

}
