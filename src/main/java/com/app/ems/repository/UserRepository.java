package com.app.ems.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.app.ems.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Custom method to find a user by their email (used for login)
    User findByEmail(String email);
}