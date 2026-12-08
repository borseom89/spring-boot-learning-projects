package com.example.Interceptor.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/device")
public class DeviceController {

    @PostMapping
    public ResponseEntity<String> response() {

        System.out.println("Controller ADDED!");
        return ResponseEntity.ok("Device Imported!");
    }
}
