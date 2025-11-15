package com.ares.SpringSecEx.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ares.SpringSecEx.model.User;

/**
 * UserRepo
 */
@Repository
public interface UserRepo extends JpaRepository<User, Long> {

  User findByUsername(String username);

}
