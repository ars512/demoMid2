package com.example.demo.service;

import com.example.demo.dto.StudentDto;
import java.util.List;

public interface StudentService {
    StudentDto add(StudentDto dto);
    StudentDto getById(Long id);
    List<StudentDto> getAll();
    StudentDto update(Long id, StudentDto dto);
    void delete(Long id);
}
