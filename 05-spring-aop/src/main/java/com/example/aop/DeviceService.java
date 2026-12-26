package com.example.aop;

import com.example.aop.dto.ResponceDevice;
import jdk.jfr.Timestamp;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class DeviceService implements DeviceInt{


    @Override
    public ResponceDevice add(Device device) {
        System.out.println(device.getName() + " End OF IP: "+device.getIp());

        ResponceDevice device1 = new ResponceDevice();
        device1.setId(device.getId());
        device1.setName(device.getName());

        return device1;
//        throw new RuntimeException("Error");
    }

    @Override
    @Timestamp
    public String getStudent(String s,String a) {
//        String s = "Hope";
        System.out.println(s.length());
        return s+a+" Who Need This shit";
    }

//    public void add(Device device) {
//        System.out.println(device.getName() + " End OF IP: "+device.getIp());
////        System.out.println("END OF IP");
//    }
}
