package com.company.tutorium.modules.userAccountManagement.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.company.tutorium.models.user.UserInputDTO;
import com.company.tutorium.models.user.UserResponseDTO;
import com.company.tutorium.modules.userAccountManagement.services.UserAccountManagementImpl;

@RestController
@RequestMapping("/account")
public class UserAccountController {

  private final UserAccountManagementImpl service;

  public UserAccountController(UserAccountManagementImpl service) {
    this.service = service;
  }

  @PostMapping("/create")
  public ResponseEntity<UserResponseDTO> createAccount(@RequestBody UserInputDTO userInput) {
    UserResponseDTO userResponseDTO = service.create(userInput);
    return ResponseEntity.ok(userResponseDTO);
  }

  @GetMapping("/get/{id}")
  public ResponseEntity<UserResponseDTO> getAccountById(@PathVariable String id) {
    return ResponseEntity.ok(service.read(Long.parseLong(id)));
  }

}
