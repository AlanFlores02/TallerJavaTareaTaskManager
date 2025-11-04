package com.hitss.springboot.task_manager.repositories;

import com.hitss.springboot.task_manager.models.Task;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long>{

}
