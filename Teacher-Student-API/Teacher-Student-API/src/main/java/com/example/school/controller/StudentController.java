package com.example.school.controller;

import com.example.school.dto.*;
import com.example.school.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService service;
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StudentDto create(@Valid @RequestBody NameRequest request) { return service.create(request); }
    @GetMapping
    public List<StudentDto> getAll() { return service.getAll(); }
    @GetMapping("/{id}")
    public StudentDto getById(@PathVariable Long id) { return service.getById(id); }
}
