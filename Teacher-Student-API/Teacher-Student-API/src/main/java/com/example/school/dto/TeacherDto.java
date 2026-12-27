package com.example.school.dto;

import java.util.List;

public record TeacherDto(Long id, String name, List<BasicDto> students) {}
