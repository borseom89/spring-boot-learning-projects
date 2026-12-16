package com.example.aop;

import org.springframework.stereotype.Service;

@Service
public class DeviceService {

    public void add(Device device) {
        System.out.println(device.getName() + " End OF IP: "+device.getIp());
    }
}
