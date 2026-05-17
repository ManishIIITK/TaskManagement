package com.resilientDev.TaskManagement.mapper;


import com.resilientDev.TaskManagement.dto.request.CreateTaskRequest;
import com.resilientDev.TaskManagement.dto.response.TaskResponse;
import com.resilientDev.TaskManagement.entity.Task;
import com.resilientDev.TaskManagement.enums.TaskStatus;
import org.springframework.stereotype.Component;

@Component
public class TaskMapper {

    public Task toEntity(CreateTaskRequest request) {

        return Task.builder()
                .title(request.title())
                .description(request.description())
                .status(TaskStatus.TODO)
                .build();
    }

    public TaskResponse toResponse(Task task) {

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
