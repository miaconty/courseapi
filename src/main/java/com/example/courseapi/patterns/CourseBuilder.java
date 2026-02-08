package com.example.courseapi.patterns;

import com.example.courseapi.model.*;

public class CourseBuilder {

    private int id;
    private String name;
    private int credits;
    private Instructor instructor;
    private String type;
    private String extra;

    public CourseBuilder id(int id) {
        this.id = id;
        return this;
    }

    public CourseBuilder name(String name) {
        this.name = name;
        return this;
    }

    public CourseBuilder credits(int credits) {
        this.credits = credits;
        return this;
    }

    public CourseBuilder instructor(Instructor instructor) {
        this.instructor = instructor;
        return this;
    }

    public CourseBuilder type(String type) {
        this.type = type;
        return this;
    }

    public CourseBuilder extra(String extra) {
        this.extra = extra;
        return this;
    }

    public Course build() {
        return CourseFactory.createCourse(type, id, name, credits, instructor, extra);
    }
}
