package com.example.school.controller;

import com.example.school.dto.*;
import com.example.school.service.TeacherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/teachers")
@RequiredArgsConstructor
public class TeacherController {
    private final TeacherService service;
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TeacherDto create(@Valid @RequestBody NameRequest request) { return service.create(request); }
    @GetMapping
    public List<TeacherDto> getAll() { return service.getAll(); }
    @GetMapping("/{id}")
    public TeacherDto getById(@PathVariable Long id) { return service.getById(id); }
    @PutMapping("/{teacherId}/students/{studentId}")
    public TeacherDto assignStudent(@PathVariable Long teacherId, @PathVariable Long studentId) {
        return service.assignStudent(teacherId, studentId);
    }

}
