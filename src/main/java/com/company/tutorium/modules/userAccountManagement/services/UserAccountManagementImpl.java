package com.company.tutorium.modules.userAccountManagement.services;

import org.springframework.stereotype.Service;

import com.company.tutorium.factory.UserFactory;
import com.company.tutorium.models.user.User;
import com.company.tutorium.models.user.UserInputDTO;
import com.company.tutorium.models.user.UserResponseDTO;
import com.company.tutorium.modules.userAccountManagement.respository.UserAccountRepository;

@Service
public class UserAccountManagementImpl implements IUserAccountManagement {

  private final UserAccountRepository repository;

  public UserAccountManagementImpl(UserAccountRepository repository) {
    this.repository = repository;
  }

  @Override
  public UserResponseDTO create(UserInputDTO userInput) {
    User user = UserFactory.createUser(userInput);
    User userResponse = repository.save(user);
    return new UserResponseDTO(
      userResponse.getEmail(),
      userResponse.getUserRole(),
      userResponse.getCreatedAt(),
      userResponse.getUpdatedAt()
    );
  }

  @Override
  public UserResponseDTO read(Long id) {
    User userResponse = repository.findById(id).orElseThrow();
    return new UserResponseDTO(
      userResponse.getEmail(),
      userResponse.getUserRole(),
      userResponse.getCreatedAt(),
      userResponse.getUpdatedAt()
    );
  }

  @Override
  public UserResponseDTO update(UserInputDTO incomingUpdateRequest) {
    return null;
  }

  @Override
  public boolean delete(Long id) {
    return false;
  }

}
