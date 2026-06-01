package com.rikkei.bai4.service;

import com.rikkei.bai4.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class CourseService {

    private final Map<String, String> courses = new HashMap<>(Map.of(
            "C001", "Spring Boot cơ bản",
            "C002", "Spring AOP nâng cao",
            "C003", "Microservices với Spring Cloud"
    ));

    public String getCourseById(String id) {
        String course = courses.get(id);
        if (course == null) {
            throw new ResourceNotFoundException("Không tìm thấy khóa học với ID: " + id);
        }
        return course;
    }

    public Map<String, String> getAllCourses() {
        return courses;
    }
}
