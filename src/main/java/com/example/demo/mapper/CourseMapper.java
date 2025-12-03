package com.example.demo.mapper;

import com.example.demo.dto.CourseDto;
import com.example.demo.models.Course;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CourseMapper {

    CourseDto toDto(Course course);
    Course toEntity(CourseDto dto);


}
