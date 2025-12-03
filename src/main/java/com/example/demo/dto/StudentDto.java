package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentDto {
    private Long id;
    private String firstName;
    private String lastName;
    private Integer age;

    private Long groupId;
    private List<Long> courseIds = new ArrayList<>();

    private String groupName;
    private List<String> courseTitles = new ArrayList<>();
}
