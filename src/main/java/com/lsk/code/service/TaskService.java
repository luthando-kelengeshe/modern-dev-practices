package com.lsk.code.service;

import com.lsk.code.dto.TaskRequest;
import com.lsk.code.dto.TaskResponse;
import com.lsk.code.enums.Status;
import com.lsk.code.model.Task;
import com.lsk.code.repo.TaskRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class TaskService {

    private final TaskRepo taskRepo;

    @Autowired
    public TaskService (TaskRepo taskRepo) {
        this.taskRepo = taskRepo;
    }

    @Transactional
    public String addTask (TaskRequest taskRequest) {
        Task task = new Task();
        task.setTitle(taskRequest.title());
        task.setDescription(taskRequest.description());
        taskRepo.save(task);
        return "Task added successfully";
    }

    public TaskResponse getTask (String title) {
        return TaskResponse.from(taskRepo.findByTitle(title));
    }

    public List<TaskResponse> getAllTasks() {
        List<Task> tasks = taskRepo.findAll();
        List<TaskResponse> taskResponses = new ArrayList<>();
        for (Task task : tasks) {
            taskResponses.add(TaskResponse.from(task));
        }
        return taskResponses;
    }

    @Transactional
    public String updateTask (TaskRequest taskRequest, Long taskId) {
        if (!taskRepo.existsById(taskId)) {
            return "Task not found";
        }
        Task task = taskRepo.findById(taskId).get();
        task.setTitle(taskRequest.title());
        task.setDescription(taskRequest.description());
        task.setStatus(Status.valueOf(taskRequest.status()));
        task.setUpdatedAt(LocalDateTime.now());
        taskRepo.save(task);
        return "Task updated successfully";
    }

    @Transactional
    public String deleteTask (Long taskId) {
        if (!taskRepo.existsById(taskId)) {
            return "Task not found";
        }
        taskRepo.deleteById(taskId);
        return "Task deleted successfully";
    }
}
