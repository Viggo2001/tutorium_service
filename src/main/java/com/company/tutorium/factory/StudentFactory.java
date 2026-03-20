package com.company.tutorium.factory;

import com.company.tutorium.models.student.Student;
import com.company.tutorium.models.student.StudentRequestDTO;
import com.company.tutorium.models.user.User;

public class StudentFactory {

  public static Student createStudent(StudentRequestDTO studentInput) {
    User user = User.builder()
      .id(studentInput.userId())
      .build();

    return Student.builder()
      .firstName(studentInput.firstName())
      .lastName(studentInput.lastName())
      .gradeLevel(studentInput.gradeLevel())
      .phone(studentInput.phone())
      .school(studentInput.school())
      .bio(studentInput.bio())
      .subjects(studentInput.subjects())
      .user(user)
      .build();
  }

}
