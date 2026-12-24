package com.bookmyrooms.main.controllers;

import com.bookmyrooms.main.services.NotificationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notification")
public class NotificationController {
    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }


    @GetMapping
    public ResponseEntity<?> sendNotification(){
        String s =  this.notificationService.sendNotification();

        return ResponseEntity.status(HttpStatus.OK).body(s);
    }
}
