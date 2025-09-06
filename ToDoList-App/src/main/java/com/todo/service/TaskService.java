package com.todo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.todo.entity.Task;
import com.todo.repository.TaskRepository;

@Service
public class TaskService {
    @Autowired
    private TaskRepository repo;

    public Task createTask(Task task) { 
    	return repo.save(task); 
    }
    
    public List<Task> getAllTasks() { 
    	return repo.findAll(); 
    }
    
    public List<Task> getTasksByPriority(String priority) { 
    	return repo.findByPriority(priority); 	
    }
    
    public Task updateTask(Long id, Task updated) {
        Task original = repo.findById(id).orElseThrow();
        
        original.setTaskDesc(updated.getTaskDesc());
        original.setPriority(updated.getPriority());
        original.setMarkethisTask(updated.isMarkethisTask());
        
        return repo.save(original);
    }
    
    public void deleteTask(Long id) {
    	repo.deleteById(id); 
    }
}
