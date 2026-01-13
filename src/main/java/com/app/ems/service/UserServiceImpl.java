package com.app.ems.service;

import java.util.Arrays;
import java.util.Collection;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.app.ems.dto.UserRegistrationDto;
import com.app.ems.model.Role;
import com.app.ems.model.User;
import com.app.ems.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository) {
        super();
        this.userRepository = userRepository;
    }

    @Override
    public User save(UserRegistrationDto registrationDto) {
        // Create new user and encrypt the password before saving
        User user = new User(registrationDto.getFirstName(), 
                             registrationDto.getLastName(), 
                             registrationDto.getEmail(),
                             passwordEncoder.encode(registrationDto.getPassword()), 
                             Arrays.asList(new Role("ROLE_USER"))); // Default role is USER

        return userRepository.save(user);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Here, "username" is actually the user's email
        User user = userRepository.findByEmail(username);
        if (user == null) {
            throw new UsernameNotFoundException("Invalid username or password.");
        }
        
        // Convert our User entity to Spring Security's User object
        return new org.springframework.security.core.userdetails.User(
                user.getEmail(), 
                user.getPassword(), 
                mapRolesToAuthorities(user.getRoles()));
    }

    // Helper method to convert our Roles to Spring Security Authorities
    private Collection<? extends GrantedAuthority> mapRolesToAuthorities(Collection<Role> roles) {
        return roles.stream().map(role -> new SimpleGrantedAuthority(role.getName())).collect(Collectors.toList());
    }
    @Override
    public User findByEmail(String email) {
        return userRepository.findByEmail(email);
    }
}