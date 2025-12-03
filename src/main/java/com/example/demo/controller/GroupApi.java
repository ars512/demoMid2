package com.example.demo.controller;

import com.example.demo.models.Group;
import com.example.demo.service.GroupService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/group")
@RequiredArgsConstructor
public class GroupApi {

    @Autowired
    private GroupService groupService;

    @GetMapping
    public ResponseEntity<?> getAll() {
        return new ResponseEntity<>(groupService.getAll(), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<?> add(@RequestBody Group group) {
        groupService.addGroup(group);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable("id") Long id,
                                    @RequestBody Group group) {
        groupService.updateGroup(group, id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
