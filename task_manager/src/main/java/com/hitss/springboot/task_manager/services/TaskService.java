package com.hitss.springboot.task_manager.services;

import java.util.List;
import java.util.Optional;

import com.hitss.springboot.task_manager.models.Task;

public interface TaskService {

  List<Task> findAll();
  Optional<Task> findById(Long id);
  Task save(Task task);
  Optional<Task> update(Long id, Task task);
  Optional<Task> delete(Long id);

}
