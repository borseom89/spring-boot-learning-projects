package com.example.aop;

import com.example.aop.dto.ResponceDevice;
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
    public ResponseEntity<ResponceDevice> targetAquired(@RequestBody Device device) {
//        service.add(device);
        return ResponseEntity.ok(service.add(device));

    }
}
