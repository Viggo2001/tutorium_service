package com.company.tutorium.factory;

import com.company.tutorium.models.user.User;
import com.company.tutorium.models.user.UserInputDTO;

public class UserFactory {

  public static User createUser(UserInputDTO userInput) {
    return User.builder()
      .email(userInput.email())
      .password(userInput.password())
      .userRole(userInput.role())
      .build();
  }

}
