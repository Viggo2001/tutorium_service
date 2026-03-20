package com.company.tutorium.models.user;

import java.time.LocalDateTime;

public record UserResponseDTO(String email, UserRole role, LocalDateTime createdAt, LocalDateTime updatedAt) {}
