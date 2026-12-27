package com.example.school.service.impl;

import com.example.school.dto.*;
import com.example.school.model.*;
import com.example.school.repository.*;
import com.example.school.mapper.SchoolMapper;
import com.example.school.common.NotFoundException;
import com.example.school.service.TeacherService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class TeacherServiceImpl implements TeacherService {
    private final TeacherRepository repository;
    private final SchoolMapper mapper;
    @Override
    public TeacherDto create(NameRequest request) {
        Teacher entity = new Teacher();
        entity.setName(request.name());
        return mapper.toTeacherDto(repository.save(entity));
    }
    @Override
    @Transactional(readOnly = true)
    public List<TeacherDto> getAll() {
        return repository.findAll().stream().map(mapper::toTeacherDto).toList();
    }
    @Override
    @Transactional(readOnly = true)
    public TeacherDto getById(Long id) { return mapper.toTeacherDto(find(id)); }
    private Teacher find(Long id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Teacher not found"));
    }
    private final StudentRepository studentRepository;
    @Override
    public TeacherDto assignStudent(Long teacherId, Long studentId) {
        Teacher teacher = find(teacherId);
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new NotFoundException("Student not found"));
        teacher.getStudents().add(student);
        student.getTeachers().add(teacher);
        return mapper.toTeacherDto(repository.save(teacher));
    }

}
