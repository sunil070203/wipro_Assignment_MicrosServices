package com.sunil.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.sunil.notify.entity.Notification;
import com.sunil.notify.exception.ResourceNotFoundException;
import com.sunil.repository.NotificationRepository;
import com.sunil.service.NotificationService;

@Service
public class NotificationServiceImpl implements NotificationService {

    @Autowired
    private NotificationRepository repository;

    @Autowired
    private JavaMailSender mailSender;

    @Override
    public List<Notification> getAllNotifications() {
        return repository.findAll();
    }

    @Override
    public Notification getNotificationById(Long id) throws ResourceNotFoundException {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Notification not found for id: " + id));
    }

    @Override
    public Notification createNotification(Notification notification) {
        Notification saved = repository.save(notification);

        // Send email after saving
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(saved.getRecipient());
        message.setSubject("New Notification");
        message.setText(saved.getMessage());
        mailSender.send(message);

        return saved;
    }

    @Override
    public Notification updateNotification(Long id, Notification notificationDetails) throws ResourceNotFoundException {
        Notification notification = getNotificationById(id);
        notification.setMessage(notificationDetails.getMessage());
        notification.setRecipient(notificationDetails.getRecipient());
        notification.setStatus(notificationDetails.getStatus());
        Notification updated = repository.save(notification);

        // Optionally send email on update as well
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(updated.getRecipient());
        message.setSubject("Updated Notification");
        message.setText(updated.getMessage());
        mailSender.send(message);

        return updated;
    }

    @Override
    public void deleteNotification(Long id) throws ResourceNotFoundException {
        Notification notification = getNotificationById(id);
        repository.delete(notification);
    }
}

