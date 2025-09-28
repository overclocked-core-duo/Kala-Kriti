package com.kalakriti.notificationservice.service;

import com.kalakriti.sharedlibrary.dto.NotificationRequest;

public interface NotificationService {

    void sendEmail(NotificationRequest request);
}
