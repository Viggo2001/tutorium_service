package com.company.tutorium.models.tutor;

public record TutorRequestDTO(
    String firstName,
    String lastName,
    String subject,
    String qualification,
    Long userId
) {}
