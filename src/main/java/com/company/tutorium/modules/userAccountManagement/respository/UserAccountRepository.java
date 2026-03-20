package com.company.tutorium.modules.userAccountManagement.respository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.company.tutorium.models.user.User;

@Repository
public interface UserAccountRepository extends JpaRepository<User, Long> {
}
