package com.example.courseapi.service;

import com.example.courseapi.dto.CourseDTO;
import com.example.courseapi.model.*;
import com.example.courseapi.patterns.CourseBuilder;
import com.example.courseapi.patterns.InMemoryCache; // Импортируем наш кэш
import com.example.courseapi.repository.CourseRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CourseService {
    private final CourseRepository repository;

    private static final String COURSES_CACHE_KEY = "all_courses_list";

    public CourseService(CourseRepository repository) {
        this.repository = repository;
    }

    public void processAndSave(CourseDTO dto) throws Exception {
        repository.create(convertToEntity(dto));

        InMemoryCache.getInstance().clear();
    }

    @SuppressWarnings("unchecked")
    public List<Course> getAllCourses() throws Exception {
        InMemoryCache cache = InMemoryCache.getInstance();


        List<Course> cachedData = (List<Course>) cache.get(COURSES_CACHE_KEY);

        if (cachedData != null) {
            System.out.println("LOG: Returning data from CACHE"); // Для проверки в консоли
            return cachedData;
        }


        System.out.println("LOG: Fetching from DATABASE");
        List<Course> courses = repository.findAll();


        cache.put(COURSES_CACHE_KEY, courses);

        return courses;
    }

    public void updateCourse(int id, CourseDTO dto) throws Exception {
        repository.update(id, convertToEntity(dto));

        InMemoryCache.getInstance().clear();
    }

    public void deleteCourse(int id) throws Exception {
        repository.delete(id);

        InMemoryCache.getInstance().clear();
    }

    private Course convertToEntity(CourseDTO dto) {
        return new CourseBuilder()
                .name(dto.name())
                .credits(dto.credits())
                .type(dto.type())
                .extra(dto.extra())
                .instructor(new Instructor(dto.instructorId(), "Staff", "staff@edu.com"))
                .build();
    }
}