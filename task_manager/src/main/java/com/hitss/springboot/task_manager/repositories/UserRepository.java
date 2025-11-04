package com.hitss.springboot.task_manager.repositories;

import com.hitss.springboot.task_manager.models.User;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long>{
    
  boolean existsByUsername(String username);
  Optional<User> findByUsername(String username);

}
