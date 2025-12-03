package com.example.demo.service.impl;

import com.example.demo.dto.StudentDto;
import com.example.demo.models.Course;
import com.example.demo.models.Group;
import com.example.demo.models.Student;
import com.example.demo.repository.CourseRepository;
import com.example.demo.repository.GroupRepository;
import com.example.demo.repository.StudentRepository;
import com.example.demo.service.StudentService;
import com.example.demo.mapper.StudentMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final GroupRepository groupRepository;
    private final CourseRepository courseRepository;
    private final StudentMapper studentMapper; // можно оставить, если понадобится позже

    public StudentServiceImpl(StudentRepository studentRepository,
                              GroupRepository groupRepository,
                              CourseRepository courseRepository,
                              StudentMapper studentMapper) {
        this.studentRepository = studentRepository;
        this.groupRepository = groupRepository;
        this.courseRepository = courseRepository;
        this.studentMapper = studentMapper;
    }

    // Вспомогательный ручной маппинг Entity -> DTO
    private StudentDto toDto(Student s) {
        if (s == null) return null;
        StudentDto dto = new StudentDto();
        dto.setId(s.getId());
        dto.setFirstName(s.getFirstName());
        dto.setLastName(s.getLastName());
        dto.setAge(s.getAge());
        if (s.getGroup() != null) {
            dto.setGroupId(s.getGroup().getId());
            dto.setGroupName(s.getGroup().getName());
        }
        List<Long> courseIds = new ArrayList<>();
        List<String> courseTitles = new ArrayList<>();
        if (s.getCourses() != null) {
            for (Course c : s.getCourses()) {
                if (c == null) continue; // пропускаем null-курсы
                courseIds.add(c.getId());
                courseTitles.add(c.getTitle());
            }
        }
        dto.setCourseIds(courseIds);
        dto.setCourseTitles(courseTitles);
        return dto;
    }

    @Override
    public StudentDto add(StudentDto dto) {
        // Создаём сущность вручную (не полагаемся на toEntity)
        Student s = new Student();
        s.setFirstName(dto.getFirstName());
        s.setLastName(dto.getLastName());
        s.setAge(dto.getAge() != null ? dto.getAge() : 0);

        if (dto.getGroupId() != null) {
            Group group = groupRepository.findById(dto.getGroupId()).orElse(null);
            s.setGroup(group);
        }

        Set<Course> courseSet = new HashSet<>();
        if (dto.getCourseIds() != null) {
            for (Long id : dto.getCourseIds()) {
                courseRepository.findById(id).ifPresent(courseSet::add); // НЕ добавляем null
            }
        }
        s.setCourses(courseSet);

        Student saved = studentRepository.save(s);
        return toDto(saved);
    }

    @Override
    public StudentDto getById(Long id) {
        return studentRepository.findById(id).map(this::toDto).orElse(null);
    }

    @Override
    public List<StudentDto> getAll() {
        List<Student> students = studentRepository.findAll();
        List<StudentDto> list = new ArrayList<>();
        for (Student s : students) {
            list.add(toDto(s));
        }
        return list;
    }

    @Override
    public StudentDto update(Long id, StudentDto dto) {
        Student existing = studentRepository.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setFirstName(dto.getFirstName());
        existing.setLastName(dto.getLastName());
        existing.setAge(dto.getAge() != null ? dto.getAge() : existing.getAge());

        if (dto.getGroupId() != null) {
            groupRepository.findById(dto.getGroupId()).ifPresent(existing::setGroup);
        } else {
            existing.setGroup(null);
        }

        Set<Course> courseSet = new HashSet<>();
        if (dto.getCourseIds() != null) {
            for (Long cId : dto.getCourseIds()) {
                courseRepository.findById(cId).ifPresent(courseSet::add); // пропуск null
            }
        }
        existing.setCourses(courseSet);

        Student updated = studentRepository.save(existing);
        return toDto(updated);
    }

    @Override
    public void delete(Long id) {
        studentRepository.deleteById(id);
    }
}
