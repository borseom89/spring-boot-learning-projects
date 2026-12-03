package com.example.demoCRUD;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("prod")
public class Email implements NotificationService{
    @Override
    public String send() {
        return "Email";
    }
}
