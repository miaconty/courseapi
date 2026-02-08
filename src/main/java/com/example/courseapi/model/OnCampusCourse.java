package com.example.courseapi.model;

public class OnCampusCourse extends Course {

    private String roomNumber;

    public OnCampusCourse(int id, String name, int credits, Instructor instructor, String roomNumber) {
        super(id, name, credits, instructor);
        this.roomNumber = roomNumber;
    }

    @Override
    public String getType() {
        return "ON_CAMPUS";
    }

    public String getRoomNumber() {
        return roomNumber;
    }
}

