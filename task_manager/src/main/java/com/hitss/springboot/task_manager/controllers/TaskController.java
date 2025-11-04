package com.hitss.springboot.task_manager.controllers;

import com.hitss.springboot.task_manager.models.Task;
import com.hitss.springboot.task_manager.services.TaskService;
import com.hitss.springboot.task_manager.utils.UtilCrud;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/tasks")
@Tag(
  name = "Tareas",
  description = "Endpoints ..."
)
public class TaskController {

  private TaskService taskService;

  public TaskController(TaskService taskService) {
    this.taskService = taskService;
  }

  @Operation(summary="Leer todas las tareas", description="Es necesario iniciar sesión para realizar esta acción.")
  @GetMapping
  @PreAuthorize("hasRole('USER')")
  public List<Task> list(){
    return taskService.findAll();
  }

  @Operation(summary="Leer la tarea {id}", description="Es necesario iniciar sesión para realizar esta acción.")
  @GetMapping("/{id}")
  public ResponseEntity<?> view(@PathVariable Long id){
    Optional<Task> taskOptional = taskService.findById(id);
    if (taskOptional.isPresent()) {
      return ResponseEntity.ok(taskOptional.orElseThrow());
    }
    return ResponseEntity.notFound().build();
  }

  @Operation(summary="Crear una nueva tarea", description="Es necesario iniciar sesión para realizar esta acción.")
  @PostMapping
  @PreAuthorize("hasRole('USER')")
  public ResponseEntity<?> create(@Valid @RequestBody Task task, BindingResult result){
    if (result.hasFieldErrors()) {
      return UtilCrud.validation(result);
    }
    return ResponseEntity.status(HttpStatus.CREATED).body(taskService.save(task));
  }

  @Operation(summary="Actualizar la tarea {id}", description="Solo el administrador puede realizar esta acción.")
  @PutMapping("/{id}")
  @PreAuthorize("hasRole('ADMIN')")
  public ResponseEntity<?> update(@Valid @RequestBody Task task, BindingResult result, @PathVariable Long id){
    if (result.hasFieldErrors()) {
      return UtilCrud.validation(result);
    }
    Optional<Task> optional = taskService.update(id, task);
    if (optional.isPresent()) {
      return ResponseEntity.status(HttpStatus.CREATED).body(optional.orElseThrow());
    }
    return ResponseEntity.notFound().build();
  }

  @Operation(summary="Eliminar la tarea {id}", description="Solo el administrador puede realizar esta acción.")
  @DeleteMapping("/{id}")
  @PreAuthorize("hasRole('ADMIN')")
  public ResponseEntity<?> delete(@PathVariable Long id){
    Optional<Task> optional = taskService.delete(id);
    if (optional.isPresent()) {
      return ResponseEntity.ok(optional.orElseThrow());
    }
    return ResponseEntity.notFound().build();
  }
}
