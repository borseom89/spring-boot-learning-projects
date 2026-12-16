package com.example.aop;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/device")
public class DeviceController {
    private DeviceService service;

    public DeviceController(DeviceService service) {
        this.service = service;
    }


    @PostMapping
    public ResponseEntity<String> targetAquired(@RequestBody Device device) {
        service.add(device);
        return ResponseEntity.ok("Executed.");

    }
}
