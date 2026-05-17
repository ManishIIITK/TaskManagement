package com.resilientDev.TaskManagement.dto.request;

import com.resilientDev.TaskManagement.enums.TaskStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateTaskStatusRequest(

        @NotNull(message = "Status is required")
        TaskStatus status
) {
}
