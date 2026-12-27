package com.example.school.service;

import com.example.school.dto.*;
import java.util.List;

public interface TeacherService {
    TeacherDto create(NameRequest request);
    List<TeacherDto> getAll();
    TeacherDto getById(Long id);
    TeacherDto assignStudent(Long teacherId, Long studentId);

}
