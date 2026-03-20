package com.company.tutorium.models.student;

import java.time.LocalDateTime;
import java.util.List;

public record StudentResponseDTO(
    String firstName,
    String lastName,
    String gradeLevel,
    String phone,
    String school,
    String bio,
    List<String> subjects,
    Long userId,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {}
