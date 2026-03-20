package com.company.tutorium.modules.createProfile.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.company.tutorium.models.student.StudentRequestDTO;
import com.company.tutorium.models.student.StudentResponseDTO;
import com.company.tutorium.modules.createProfile.services.CreateStudentProfileService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/student/profile")
public class CreateStudentProfileController {

  private final CreateStudentProfileService service;

  public CreateStudentProfileController(CreateStudentProfileService service) {
    this.service = service;
  }

  @PostMapping("/create")
  public ResponseEntity<StudentResponseDTO> createStudent(@Valid @RequestBody StudentRequestDTO studentRequest) {
    StudentResponseDTO response = service.createProfile(studentRequest);
    return ResponseEntity.ok(response);
  }

}
