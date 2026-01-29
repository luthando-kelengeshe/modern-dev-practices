package com.lsk.code.dto;

import com.lsk.code.enums.Status;
import com.lsk.code.model.Task;

import java.time.LocalDateTime;

public record TaskResponse(
        Long id,
        String title,
        String description,
        Status status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static TaskResponse from (Task task) {
        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getCreatedAt(),
                task.getUpdatedAt()
        );
    }
}
