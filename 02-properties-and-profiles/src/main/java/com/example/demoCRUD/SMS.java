package com.example.demoCRUD;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile({"dev","staging","default"})
public class SMS implements NotificationService{
    @Override
    public String send() {
        return "SMS";
    }
}
