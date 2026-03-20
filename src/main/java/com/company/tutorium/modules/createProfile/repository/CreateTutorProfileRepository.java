package com.company.tutorium.modules.createProfile.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.company.tutorium.models.tutor.Tutor;

@Repository
public interface CreateTutorProfileRepository extends JpaRepository<Tutor, Long> {
}
