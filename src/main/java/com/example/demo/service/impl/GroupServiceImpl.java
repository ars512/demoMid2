package com.example.demo.service.impl;

import com.example.demo.models.Group;
import com.example.demo.repository.GroupRepository;
import com.example.demo.service.GroupService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GroupServiceImpl implements GroupService {

    private final GroupRepository groupRepository;

    @Override
    public List<Group> getAll() {
        return groupRepository.findAll();
    }

    @Override
    public void addGroup(Group group) {
        groupRepository.save(group);
    }

    @Override
    public void updateGroup(Group group, Long id) {
        Group update = groupRepository.findById(id).orElse(null);
        update.setName(group.getName());
        update.setYear(group.getYear());
        groupRepository.save(update);
    }
}
