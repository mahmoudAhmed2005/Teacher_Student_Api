package com.example.school.service;

import com.example.school.dto.*;
import java.util.List;

public interface StudentService {
    StudentDto create(NameRequest request);
    List<StudentDto> getAll();
    StudentDto getById(Long id);
}
