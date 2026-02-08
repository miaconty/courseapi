package com.example.courseapi.model;

public abstract class Course extends BaseEntity {

    protected int credits;
    protected Instructor instructor;

    public Course(int id, String name, int credits, Instructor instructor) {
        super(id, name);
        this.credits = credits;
        this.instructor = instructor;
    }

    public int getCredits() {
        return credits;
    }

    public Instructor getInstructor() {
        return instructor;
    }
}


