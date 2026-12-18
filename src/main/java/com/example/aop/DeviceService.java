package com.example.aop;

import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class DeviceService {

    public add(Device device) {
        System.out.println(device.getName() + " End OF IP: "+device.getIp());
//        System.out.println("END OF IP");

        Random random = new Random();
        int a = random.nextInt(1,3);

        if (a==2) {
            try {
                Thread.sleep(3000);
            } catch (Exception e) {}
            return true;
        }
        return false;
    }

//    public void add(Device device) {
//        System.out.println(device.getName() + " End OF IP: "+device.getIp());
////        System.out.println("END OF IP");
//    }
}
