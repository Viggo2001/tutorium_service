package com.company.tutorium.modules.createProfile.services;

import org.springframework.stereotype.Service;

import com.company.tutorium.factory.TutorFactory;
import com.company.tutorium.models.tutor.Tutor;
import com.company.tutorium.models.tutor.TutorRequestDTO;
import com.company.tutorium.models.tutor.TutorResponseDTO;
import com.company.tutorium.modules.createProfile.repository.CreateTutorProfileRepository;

@Service
public class CreateTutorProfileService implements ICreateTutorProfileService {

  private final CreateTutorProfileRepository repository;

  public CreateTutorProfileService(CreateTutorProfileRepository repository) {
    this.repository = repository;
  }

  @Override
  public TutorResponseDTO createProfile(TutorRequestDTO tutorRequest) {
    Tutor tutor = TutorFactory.createTutor(tutorRequest);
    Tutor result = repository.save(tutor);
    return new TutorResponseDTO(
      result.getFirstName(),
      result.getLastName(),
      result.getSubject(),
      result.getQualification(),
      result.getUser().getId(),
      result.getCreatedAt(),
      result.getUpdatedAt()
    );
  }

}
