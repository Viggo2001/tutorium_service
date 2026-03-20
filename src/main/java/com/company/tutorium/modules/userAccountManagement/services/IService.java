package com.company.tutorium.modules.userAccountManagement.services;

public interface IService<T, ID, DTO> {
  T create(DTO dto);
  T read(ID id);
  T update(DTO dto);
  boolean delete(ID id);
}
