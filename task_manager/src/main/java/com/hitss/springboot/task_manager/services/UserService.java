package com.hitss.springboot.task_manager.services;

import com.hitss.springboot.task_manager.models.User;

import java.util.List;

public interface UserService {
  
  List<User> findAll();
  User save(User user);
  boolean existsByUsername(String username);

}
