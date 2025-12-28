package com.examly.springapp.controller;

import com.examly.springapp.model.UserRoleMapping;
import com.examly.springapp.service.UserRoleMappingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/userRoleMappings")
public class UserRoleMappingController {

    @Autowired
    private UserRoleMappingService service;

    @PostMapping
    public ResponseEntity<UserRoleMapping> add(@RequestBody UserRoleMapping mapping) {
        return new ResponseEntity<>(service.create(mapping), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<UserRoleMapping>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserRoleMapping> getById(@PathVariable Long id) {
        UserRoleMapping mapping = service.getById(id);
        return mapping != null
                ? ResponseEntity.ok(mapping)
                : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserRoleMapping> update(
            @PathVariable Long id,
            @RequestBody UserRoleMapping mapping) {
        UserRoleMapping updated = service.update(id, mapping);
        return updated != null
                ? ResponseEntity.ok(updated)
                : ResponseEntity.notFound().build();
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<UserRoleMapping>> getByUserId(@PathVariable Long userId) {
        List<UserRoleMapping> list = service.getByUserId(userId);
        return list.isEmpty()
                ? ResponseEntity.noContent().build()
                : ResponseEntity.ok(list);
    }

    @GetMapping("/user/{userId}/role/{roleId}")
    public ResponseEntity<UserRoleMapping> getByUserIdAndRoleId(
            @PathVariable Long userId,
            @PathVariable Long roleId) {
        UserRoleMapping mapping = service.getByUserIdAndRoleId(userId, roleId);
        return mapping != null
                ? ResponseEntity.ok(mapping)
                : ResponseEntity.notFound().build();
    }
}
