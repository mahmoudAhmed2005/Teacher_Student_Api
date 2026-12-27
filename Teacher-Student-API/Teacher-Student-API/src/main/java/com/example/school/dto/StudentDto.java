package com.example.school.dto;

import java.util.List;

public record StudentDto(Long id, String name, List<BasicDto> teachers) {}
