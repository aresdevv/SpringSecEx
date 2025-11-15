package com.ares.SpringSecEx.service;

import org.springframework.stereotype.Service;

import com.ares.SpringSecEx.model.User;
import com.ares.SpringSecEx.repository.UserRepo;

import lombok.RequiredArgsConstructor;

@Service
public class UserService {

  private final UserRepo userRepo;

  public UserService(UserRepo userRepo) {
    this.userRepo = userRepo;
  }

  public User register(User user) {
    return userRepo.save(user);
  }
}
