package com.example.school.mapper;

import com.example.school.dto.*;
import com.example.school.model.*;
import org.springframework.stereotype.Component;

@Component
public class SchoolMapper {
    public TeacherDto toTeacherDto(Teacher teacher) {
        return new TeacherDto(teacher.getId(), teacher.getName(), teacher.getStudents().stream()
                .map(s -> new BasicDto(s.getId(), s.getName())).toList());
    }
    public StudentDto toStudentDto(Student student) {
        return new StudentDto(student.getId(), student.getName(), student.getTeachers().stream()
                .map(t -> new BasicDto(t.getId(), t.getName())).toList());
    }
}
