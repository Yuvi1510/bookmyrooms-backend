package com.bookmyrooms.main.services;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("staging")
public class DummyNotificationServiceImpl implements NotificationService{
    @Override
    public String sendNotification() {
        return "Dummy notification sent";
    }
}
