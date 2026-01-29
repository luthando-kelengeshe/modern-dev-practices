package com.lsk.code.controller;

import com.lsk.code.dto.TaskRequest;
import com.lsk.code.dto.TaskResponse;
import com.lsk.code.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    @Autowired
    public TaskController (TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping("/add")
    public ResponseEntity<String> addTask (@RequestBody @Valid TaskRequest taskRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(taskService.addTask(taskRequest));
    }

    @GetMapping("/get")
    public ResponseEntity<TaskResponse> getTask (@RequestParam String title) {
        return ResponseEntity.status(HttpStatus.OK).body(taskService.getTask(title));
    }

    @GetMapping()
    public ResponseEntity<List<TaskResponse>> getTasks () {
        return ResponseEntity.status(HttpStatus.OK).body(taskService.getAllTasks());
    }

    @PutMapping("/update")
    public ResponseEntity<String> updateTask (@RequestBody @Valid TaskRequest taskRequest, @RequestParam Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(taskService.updateTask(taskRequest, id));
    }

    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteTask (@RequestParam Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(taskService.deleteTask(id));
    }
}
