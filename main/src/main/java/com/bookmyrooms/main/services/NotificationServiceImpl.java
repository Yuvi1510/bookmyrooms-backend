package com.bookmyrooms.main.services;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile({"dev","prod"})
public class NotificationServiceImpl implements NotificationService{
    @Override
    public String sendNotification() {
        return "Real notification sent";
    }
}
