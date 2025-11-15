package com.ares.SpringSecEx.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.ares.SpringSecEx.model.User;
import com.ares.SpringSecEx.model.UserPrincipal;
import com.ares.SpringSecEx.repository.UserRepo;

/**
 * UserDetailsService
 */
@Service
public class MyUserDetailsService implements UserDetailsService {

  private final UserRepo userRepo;

  public MyUserDetailsService(UserRepo userRepo) {
    this.userRepo = userRepo;
  }

  @Override
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

    User user = userRepo.findByUsername(username);

    if (user == null) {
      throw new UsernameNotFoundException("not found username");
    }
    return new UserPrincipal(user);
  }
}
