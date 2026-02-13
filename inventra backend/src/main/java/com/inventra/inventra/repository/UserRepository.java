package com.inventra.inventra.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.inventra.inventra.model.User;

public interface UserRepository extends JpaRepository<User,Long> {

    User findByEmail(String email);

    User findByResetToken(String token);
}
