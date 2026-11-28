package com.tharun.devopsapi;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class TaskController {

    private final TaskRepository repo;

    public TaskController(TaskRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/api/tasks")
    public List<Task> all() {
        return repo.findAll();
    }

    @PostMapping("/api/tasks")
    public Task create(@RequestBody Task task) {
        return repo.save(task);
    }
}

