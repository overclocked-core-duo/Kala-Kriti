package com.kalakriti.notificationservice.controller;

import com.kalakriti.notificationservice.service.NotificationService;
import com.kalakriti.sharedlibrary.dto.ApiResponse;
import com.kalakriti.sharedlibrary.dto.NotificationRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping("/email")
    public ResponseEntity<ApiResponse> sendEmailNotification(@Valid @RequestBody NotificationRequest request) {
        notificationService.sendEmail(request);
        return ResponseEntity.ok(ApiResponse.success("Email notification sent successfully."));
    }
}
