package com.example.demo.service;

import com.example.demo.models.Course;
import java.util.List;

public interface CourseService {
    List<Course> getAll();
    void addCourse(Course course);
    void updateCourse(Course course, Long id);
}
