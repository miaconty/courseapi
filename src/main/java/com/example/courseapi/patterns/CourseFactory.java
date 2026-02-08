package com.example.courseapi.patterns;

import com.example.courseapi.model.*;

public class CourseFactory {

    public static Course createCourse(
            String type,
            int id,
            String name,
            int credits,
            Instructor instructor,
            String extra
    ) {
        if ("ONLINE".equalsIgnoreCase(type)) {
            return new OnlineCourse(id, name, credits, instructor, extra);
        } else {
            return new OnCampusCourse(id, name, credits, instructor, extra);
        }
    }
}

