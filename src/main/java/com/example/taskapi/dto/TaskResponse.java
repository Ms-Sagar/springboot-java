// src/main/java/com/example/taskapi/dto/TaskResponse.java
package com.example.taskapi.dto;

import com.example.taskapi.model.Task;

public record TaskResponse(Long id, String title, String description, boolean completed) {
    public static TaskResponse from(Task task) {
        return new TaskResponse(task.getId(), task.getTitle(), task.getDescription(), task.isCompleted());
    }
}