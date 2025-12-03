package com.example.demo.service;

import com.example.demo.models.Group;
import java.util.List;

public interface GroupService {
    List<Group> getAll();
    void addGroup(Group group);
    void updateGroup(Group group, Long id);
}
