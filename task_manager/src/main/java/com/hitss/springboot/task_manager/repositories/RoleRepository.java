package com.hitss.springboot.task_manager.repositories;

import com.hitss.springboot.task_manager.models.Role;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long>{
  
  Optional<Role> findByName(String name);

}
