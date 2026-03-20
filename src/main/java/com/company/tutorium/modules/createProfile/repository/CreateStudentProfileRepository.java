package com.company.tutorium.modules.createProfile.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.company.tutorium.models.student.Student;

@Repository
public interface CreateStudentProfileRepository extends JpaRepository<Student, Long> {
}
