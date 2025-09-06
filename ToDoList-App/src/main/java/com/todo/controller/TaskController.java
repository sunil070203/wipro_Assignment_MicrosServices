package com.todo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.todo.entity.Task;
import com.todo.repository.TaskRepository;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/api/tasks")
public class TaskController {
    @Autowired
    private TaskRepository taskRepo;

    @PostMapping
    public Task createTask(@RequestBody Task task) { return taskRepo.save(task); }

    
    @GetMapping("/home")
    public String home() {
        return "Welcome to To-Do Application";
    }
    
    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @RequestBody Task task) {
        task.setId(id);
        return taskRepo.save(task);
    }
    
    

    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) { taskRepo.deleteById(id); }

    
    @GetMapping
    public List<Task> getAllTasks() { return taskRepo.findAll(); }

    
    
    @GetMapping("/priority/{priority}")
    public List<Task> getTasksByPriority(@PathVariable String priority) {
        return taskRepo.findByPriority(priority);
    }
}

