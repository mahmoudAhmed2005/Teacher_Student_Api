package com.example.school.service.impl;

import com.example.school.dto.*;
import com.example.school.model.*;
import com.example.school.repository.*;
import com.example.school.mapper.SchoolMapper;
import com.example.school.common.NotFoundException;
import com.example.school.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    private final StudentRepository repository;
    private final SchoolMapper mapper;
    @Override
    public StudentDto create(NameRequest request) {
        Student entity = new Student();
        entity.setName(request.name());
        return mapper.toStudentDto(repository.save(entity));
    }
    @Override
    @Transactional(readOnly = true)
    public List<StudentDto> getAll() {
        return repository.findAll().stream().map(mapper::toStudentDto).toList();
    }
    @Override
    @Transactional(readOnly = true)
    public StudentDto getById(Long id) { return mapper.toStudentDto(find(id)); }
    private Student find(Long id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Student not found"));
    }
}
