package com.example.demo.service;
import com.example.demo.models.Group;
import com.example.demo.repository.GroupRepository;
import com.example.demo.service.impl.GroupServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GroupServiceImplTest {

    private GroupRepository groupRepository;
    private GroupServiceImpl groupService;

    @BeforeEach
    void setUp() {
        groupRepository = mock(GroupRepository.class);
        groupService = new GroupServiceImpl(groupRepository);
    }
    @Test
    void testGetAll() {
        Group g1 = new Group();
        Group g2 = new Group();
        when(groupRepository.findAll()).thenReturn(Arrays.asList(g1, g2));

        assertEquals(2, groupService.getAll().size());
    }
    @Test
    void testAddGroup() {
        Group g = new Group();
        groupService.addGroup(g);
        verify(groupRepository, times(1)).save(g);
    }
    @Test
    void testUpdateGroup() {
        Group existing = new Group();
        existing.setId(1L);
        existing.setName("Old");
        Group update = new Group();
        update.setName("New");
        update.setYear(2025);

        when(groupRepository.findById(1L)).thenReturn(Optional.of(existing));
        groupService.updateGroup(update, 1L);

        verify(groupRepository).save(existing);
        assertEquals("New", existing.getName());
        assertEquals(2025, existing.getYear());
    }
}
