package com.company.tutorium.factory;

import com.company.tutorium.models.tutor.Tutor;
import com.company.tutorium.models.tutor.TutorRequestDTO;
import com.company.tutorium.models.user.User;

public class TutorFactory {

  public static Tutor createTutor(TutorRequestDTO tutorRequest) {
    User user = User.builder()
      .id(tutorRequest.userId())
      .build();

    return Tutor.builder()
      .firstName(tutorRequest.firstName())
      .lastName(tutorRequest.lastName())
      .subject(tutorRequest.subject())
      .qualification(tutorRequest.qualification())
      .user(user)
      .build();
  }

}
