package com.example.demo.service.impl;

import com.example.demo.dto.StudentDto;
import com.example.demo.mapper.StudentMapper;
import com.example.demo.models.Course;
import com.example.demo.models.Group;
import com.example.demo.models.Student;
import com.example.demo.repository.CourseRepository;
import com.example.demo.repository.GroupRepository;
import com.example.demo.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceImplTest {

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private GroupRepository groupRepository;
    @Mock
    private CourseRepository courseRepository;
    @Mock
    private StudentMapper studentMapper;




    @InjectMocks
    private StudentServiceImpl studentService;

    private Student makeStudent(Long id, String firstName, String lastName, int age, Group group, Set<Course> courses) {
        Student s = new Student();
        s.setId(id);
        s.setFirstName(firstName);
        s.setLastName(lastName);
        s.setAge(age);
        s.setGroup(group);
        s.setCourses(courses != null ? courses : new HashSet<>());
        return s;
    }

    private StudentDto makeDto(Long id, String firstName, String lastName, Integer age, Long groupId, List<Long> courseIds) {
        StudentDto dto = new StudentDto();
        dto.setId(id);
        dto.setFirstName(firstName);
        dto.setLastName(lastName);
        dto.setAge(age);
        dto.setGroupId(groupId);
        dto.setCourseIds(courseIds != null ? courseIds : new ArrayList<>());
        return dto;
    }

    @Test
    void add_ShouldSaveStudentAndReturnDto() {
        StudentDto input = makeDto(null, "Ivan", "Petrov", 21, 1L, Arrays.asList(1L, 2L));

        Group group = new Group(1L, 2024, "CS-101");
        Course course1 = new Course(1L, 3, "Java");
        Course course2 = new Course(2L, 4, "DB");

        when(groupRepository.findById(1L)).thenReturn(Optional.of(group));


        when(courseRepository.findById(1L)).thenReturn(Optional.of(course1));
        when(courseRepository.findById(2L)).thenReturn(Optional.of(course2));


        Set<Course> savedCourses = new HashSet<>(Arrays.asList(course1, course2));
        Student saved = makeStudent(10L, "Ivan", "Petrov", 21, group, savedCourses);

        when(studentRepository.save(any(Student.class))).thenReturn(saved);


        StudentDto result = studentService.add(input);


        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(10L);
        assertThat(result.getFirstName()).isEqualTo("Ivan");
        assertThat(result.getGroupId()).isEqualTo(1L);
        assertThat(result.getGroupName()).isEqualTo("CS-101");
        assertThat(result.getCourseIds()).containsExactlyInAnyOrder(1L, 2L);
        assertThat(result.getCourseTitles()).containsExactlyInAnyOrder("Java", "DB");

        verify(groupRepository, times(1)).findById(1L);
        verify(courseRepository, times(1)).findById(1L);
        verify(courseRepository, times(1)).findById(2L);
        verify(studentRepository, times(1)).save(any(Student.class));
    }

    @Test
    void getById_WhenExists_ShouldReturnDto() {
        Group group = new Group(2L, 2025, "CS-102");
        Course c = new Course(5L, 3, "Algorithms");
        Student s = makeStudent(5L, "Anna", "Smith", 20, group, new HashSet<>(Collections.singletonList(c)));

        when(studentRepository.findById(5L)).thenReturn(Optional.of(s));

        StudentDto dto = studentService.getById(5L);

        assertThat(dto).isNotNull();
        assertThat(dto.getId()).isEqualTo(5L);
        assertThat(dto.getFirstName()).isEqualTo("Anna");
        assertThat(dto.getGroupName()).isEqualTo("CS-102");
        assertThat(dto.getCourseTitles()).contains("Algorithms");

        verify(studentRepository, times(1)).findById(5L);
    }

    @Test
    void getById_WhenNotFound_ShouldReturnNull() {
        when(studentRepository.findById(999L)).thenReturn(Optional.empty());

        StudentDto dto = studentService.getById(999L);

        assertThat(dto).isNull();
        verify(studentRepository, times(1)).findById(999L);
    }

    @Test
    void getAll_ShouldReturnAllDtos() {
        Student s1 = makeStudent(1L, "A", "B", 20, null, null);
        Student s2 = makeStudent(2L, "C", "D", 22, null, null);

        when(studentRepository.findAll()).thenReturn(Arrays.asList(s1, s2));

        List<StudentDto> list = studentService.getAll();

        assertThat(list).isNotNull();
        assertThat(list).hasSize(2);
        assertThat(list).extracting(StudentDto::getId).containsExactlyInAnyOrder(1L, 2L);

        verify(studentRepository, times(1)).findAll();
    }

    @Test
    void update_WhenStudentMissing_ShouldReturnNull() {
        StudentDto updateDto = makeDto(null, "X", "Y", 30, null, Collections.emptyList());
        when(studentRepository.findById(999L)).thenReturn(Optional.empty());

        StudentDto res = studentService.update(999L, updateDto);

        assertThat(res).isNull();
        verify(studentRepository, times(1)).findById(999L);
    }

    @Test
    void update_WhenExists_ShouldSaveAndReturnDto() {
        Group oldGroup = new Group(1L, 2024, "CS-101");
        Student existing = makeStudent(7L, "Old", "Name", 19, oldGroup, new HashSet<>());

        when(studentRepository.findById(7L)).thenReturn(Optional.of(existing));

        StudentDto updateDto = makeDto(null, "New", "Surname", 21, null, Arrays.asList());

        Student updated = makeStudent(7L, "New", "Surname", 21, null, new HashSet<>());
        when(studentRepository.save(any(Student.class))).thenReturn(updated);

        StudentDto res = studentService.update(7L, updateDto);

        assertThat(res).isNotNull();
        assertThat(res.getId()).isEqualTo(7L);
        assertThat(res.getFirstName()).isEqualTo("New");
        assertThat(res.getGroupId()).isNull();

        verify(studentRepository, times(1)).findById(7L);
        verify(studentRepository, times(1)).save(any(Student.class));
    }

    @Test
    void delete_ShouldCallRepositoryDelete() {
        doNothing().when(studentRepository).deleteById(3L);

        studentService.delete(3L);

        verify(studentRepository, times(1)).deleteById(3L);
    }
}
