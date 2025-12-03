package com.example.demo.service.impl;

import com.example.demo.models.Course;
import com.example.demo.repository.CourseRepository;
import com.example.demo.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {
    private final CourseRepository courseRepository;

    @Override
    public List<Course> getAll(){
        return courseRepository.findAll();
    }
    @Override
    public void addCourse(Course course){
        courseRepository.save(course);
    }
    @Override
    public void updateCourse(Course course, Long id){
        Course upd = courseRepository.findById(id).orElse(null);
        upd.setCredits(course.getCredits());
        upd.setTitle(course.getTitle());
        courseRepository.save(upd);
    }
}
