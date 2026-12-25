// src/main/java/com/example/taskapi/dto/TaskRequest.java
package com.example.taskapi.dto;

import jakarta.validation.constraints.NotBlank;

public record TaskRequest(
        @NotBlank(message = "Title is required") String title,
        String description,
        boolean completed
) {}