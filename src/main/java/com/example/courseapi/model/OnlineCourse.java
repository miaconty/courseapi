package com.example.courseapi.model;

public class OnlineCourse extends Course {

    private String platformUrl;

    public OnlineCourse(int id, String name, int credits, Instructor instructor, String platformUrl) {
        super(id, name, credits, instructor);
        this.platformUrl = platformUrl;
    }

    @Override
    public String getType() {
        return "ONLINE";
    }

    public String getPlatformUrl() {
        return platformUrl;
    }
}


