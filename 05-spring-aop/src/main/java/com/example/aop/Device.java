package com.example.aop;

public class Device {
    private int id;
    private String name;
    private String ip;

    public Device(int id, String name, String ip) {
        this.id = id;
        this.name = name;
        this.ip = ip;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getIp() {
        return ip;
    }
}
