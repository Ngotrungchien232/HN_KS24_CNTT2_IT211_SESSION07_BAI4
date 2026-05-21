package com.session07_bai4.service;


import com.session07_bai4.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class CourseService {

    // Du lieu gia lap - khong co database
    private static final Map<Long, String> courses = new HashMap<>();
    static {
        courses.put(1L, "Java Co Ban");
        courses.put(2L, "Spring Boot");
        courses.put(3L, "AOP Nang Cao");
    }

    // Khong co try-catch - Service sach se, chi co nghiep vu
    public String getCourseById(Long id) {
        String course = courses.get(id);
        if (course == null) {
            // Nem exception, @AfterThrowing tu dong bat de log
            throw new ResourceNotFoundException("Course", id);
        }
        return course;
    }

    public String getAllCourses() {
        return courses.toString();
    }
}
