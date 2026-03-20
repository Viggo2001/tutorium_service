package com.company.tutorium.modules.createProfile.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.company.tutorium.models.tutor.TutorRequestDTO;
import com.company.tutorium.models.tutor.TutorResponseDTO;
import com.company.tutorium.modules.createProfile.services.CreateTutorProfileService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/tutor/profile")
public class CreateTutorProfileController {

  private final CreateTutorProfileService service;

  public CreateTutorProfileController(CreateTutorProfileService service) {
    this.service = service;
  }

  @PostMapping("/create")
  public ResponseEntity<TutorResponseDTO> createTutor(@Valid @RequestBody TutorRequestDTO tutorRequest) {
    TutorResponseDTO response = service.createProfile(tutorRequest);
    return ResponseEntity.ok(response);
  }

}
