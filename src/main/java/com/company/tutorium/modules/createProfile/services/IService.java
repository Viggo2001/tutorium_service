package com.company.tutorium.modules.createProfile.services;

public interface IService<T, R> {
  R createProfile(T input);
}
