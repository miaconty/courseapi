package com.example.courseapi.dto;

public record CourseDTO(
        String name,
        int credits,
        int instructorId,
        String type,
        String extra
) {}