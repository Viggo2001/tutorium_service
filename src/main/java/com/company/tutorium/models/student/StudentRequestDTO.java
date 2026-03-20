package com.company.tutorium.models.student;

import java.util.List;

public record StudentRequestDTO(
    String firstName,
    String lastName,
    String gradeLevel,
    String phone,
    String school,
    String bio,
    List<String> subjects,
    Long userId
) {}
