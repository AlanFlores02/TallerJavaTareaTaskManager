package com.hitss.springboot.task_manager.services.impl;

import com.hitss.springboot.task_manager.models.Role;
import com.hitss.springboot.task_manager.models.User;
import com.hitss.springboot.task_manager.repositories.RoleRepository;
import com.hitss.springboot.task_manager.repositories.UserRepository;
import com.hitss.springboot.task_manager.services.UserService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserServiceImpl implements UserService{

  private UserRepository userRepository;
  private RoleRepository roleRepository;
  private PasswordEncoder passwordEncoder;

  public UserServiceImpl(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder) {
    this.userRepository = userRepository;
    this.roleRepository = roleRepository;
    this.passwordEncoder = passwordEncoder;
  }

  @Override
  @Transactional(readOnly = true)
  public List<User> findAll() {
    return userRepository.findAll();
  }

  @Override
  @Transactional
  public User save(User user) {
    Optional<Role> optionalRole = roleRepository.findByName("ROLE_USER");
    List<Role> roles = new ArrayList<>();

    optionalRole.ifPresent(roles::add);

    if (user.isAdmin()) {
      Optional<Role> optionalRoleUser = roleRepository.findByName("ROLE_ADMIN");
      optionalRoleUser.ifPresent(roles::add); 
    }

    user.setRoles(roles);
    user.setPassword(passwordEncoder.encode(user.getPassword()));
    return userRepository.save(user);
  }

  @Transactional(readOnly = true)
  @Override
  public boolean existsByUsername(String username) {
    return userRepository.existsByUsername(username);
  }
    
}
