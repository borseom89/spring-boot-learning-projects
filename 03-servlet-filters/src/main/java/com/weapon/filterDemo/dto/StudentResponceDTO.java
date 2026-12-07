package com.weapon.filterDemo.dto;

public class StudentResponceDTO {
    private String name;
    private String email;

    public StudentResponceDTO(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}
