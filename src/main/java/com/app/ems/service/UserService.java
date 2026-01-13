package com.app.ems.service;

import com.app.ems.model.User;
import com.app.ems.dto.UserRegistrationDto;
import org.springframework.security.core.userdetails.UserDetailsService;

// We extend UserDetailsService so Spring Security can use this for login
public interface UserService extends UserDetailsService {
    User save(UserRegistrationDto registrationDto);
    User findByEmail(String email);
}