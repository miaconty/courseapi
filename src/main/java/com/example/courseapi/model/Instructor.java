package com.example.courseapi.model;

public class Instructor extends BaseEntity {

    private String email;

    public Instructor(int id, String name, String email) {
        super(id, name);
        this.email = email;
    }

    @Override
    public String getType() {
        return "INSTRUCTOR";
    }

    public String getEmail() {
        return email;
    }
}


