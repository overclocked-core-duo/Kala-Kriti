package com.kalakriti.notificationservice.service;

import com.kalakriti.notificationservice.config.NotificationProperties;
import com.kalakriti.sharedlibrary.dto.NotificationRequest;
import com.kalakriti.sharedlibrary.exception.BadRequestException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailNotificationService implements NotificationService {

    private static final Logger LOGGER = LoggerFactory.getLogger(EmailNotificationService.class);

    private final JavaMailSender mailSender;
    private final NotificationProperties notificationProperties;

    public EmailNotificationService(JavaMailSender mailSender,
                                    NotificationProperties notificationProperties) {
        this.mailSender = mailSender;
        this.notificationProperties = notificationProperties;
    }

    @Override
    public void sendEmail(NotificationRequest request) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(notificationProperties.getDefaultFrom());
        message.setTo(request.to());
        message.setSubject(request.subject());
        message.setText(request.body());

        try {
            mailSender.send(message);
            LOGGER.info("Sent notification email to {} with subject {}", request.to(), request.subject());
        } catch (MailException ex) {
            LOGGER.error("Failed to send notification email to {}", request.to(), ex);
            throw new BadRequestException("Unable to send email notification at this time. Please try again later.");
        }
    }
}
