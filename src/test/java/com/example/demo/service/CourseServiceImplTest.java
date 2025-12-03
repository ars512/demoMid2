package com.example.demo.service;
import com.example.demo.models.Course;
import com.example.demo.repository.CourseRepository;
import com.example.demo.service.impl.CourseServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CourseServiceImplTest {

    private CourseRepository courseRepository;
    private CourseServiceImpl courseService;

    @BeforeEach
    void setUp() {
        courseRepository = mock(CourseRepository.class);
        courseService = new CourseServiceImpl(courseRepository);
    }
    @Test
    void testGetAll() {
        Course c1 = new Course();
        c1.setId(1L);
        Course c2 = new Course();
        c2.setId(2L);
        when(courseRepository.findAll()).thenReturn(Arrays.asList(c1, c2));
        assertEquals(2, courseService.getAll().size());
    }
    @Test
    void testAddCourse() {
        Course course = new Course();
        courseService.addCourse(course);
        verify(courseRepository, times(1)).save(course);
    }
    @Test
    void testUpdateCourse() {
        Course existing = new Course();
        existing.setId(1L);
        existing.setTitle("Old");
        existing.setCredits(3);
        Course update = new Course();
        update.setTitle("New");
        update.setCredits(5);

        when(courseRepository.findById(1L)).thenReturn(Optional.of(existing));

        courseService.updateCourse(update, 1L);

        verify(courseRepository).save(existing);
        assertEquals("New", existing.getTitle());
        assertEquals(5, existing.getCredits());




    }
}
