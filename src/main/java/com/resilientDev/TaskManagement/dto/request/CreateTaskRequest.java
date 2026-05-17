package com.resilientDev.TaskManagement.dto.request;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateTaskRequest(

        @NotBlank(message = "Title is required")
        @Size(max = 100,
                message = "Title cannot exceed 100 characters")
        String title,

        @Size(max = 1000,
                message = "Description cannot exceed 1000 characters")
        String description
) {
}
