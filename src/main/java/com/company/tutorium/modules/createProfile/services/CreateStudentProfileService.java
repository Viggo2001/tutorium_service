package com.company.tutorium.modules.createProfile.services;

import org.springframework.stereotype.Service;

import com.company.tutorium.factory.StudentFactory;
import com.company.tutorium.models.student.Student;
import com.company.tutorium.models.student.StudentRequestDTO;
import com.company.tutorium.models.student.StudentResponseDTO;
import com.company.tutorium.modules.createProfile.repository.CreateStudentProfileRepository;

@Service
public class CreateStudentProfileService implements ICreateStudentProfileService {

  private final CreateStudentProfileRepository repository;

  public CreateStudentProfileService(CreateStudentProfileRepository repository) {
    this.repository = repository;
  }

  @Override
  public StudentResponseDTO createProfile(StudentRequestDTO studentRequestDTO) {
    Student student = StudentFactory.createStudent(studentRequestDTO);
    Student result = repository.save(student);
    return new StudentResponseDTO(
      result.getFirstName(),
      result.getLastName(),
      result.getGradeLevel(),
      result.getPhone(),
      result.getSchool(),
      result.getBio(),
      result.getSubjects(),
      result.getUser().getId(),
      result.getCreatedAt(),
      result.getUpdatedAt()
    );
  }

}
