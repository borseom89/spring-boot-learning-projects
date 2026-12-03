package com.example.demoCRUD;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ControllerDemo {
    private NotificationService notificationService;

    public ControllerDemo(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @Value("${app.message.msg}")
    private String msg;

    @GetMapping
    public String hello() {
        return notificationService.send();
    }
}
