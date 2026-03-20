package com.company.tutorium.models.tutor;

import java.time.LocalDateTime;

public record TutorResponseDTO(
    String firstName,
    String lastName,
    String subject,
    String qualification,
    Long userId,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {}
