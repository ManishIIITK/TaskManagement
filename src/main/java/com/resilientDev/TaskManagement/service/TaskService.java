package com.resilientDev.TaskManagement.service;


import com.resilientDev.TaskManagement.dto.request.CreateTaskRequest;
import com.resilientDev.TaskManagement.dto.request.UpdateTaskRequest;
import com.resilientDev.TaskManagement.dto.request.UpdateTaskStatusRequest;
import com.resilientDev.TaskManagement.dto.response.PageResponse;
import com.resilientDev.TaskManagement.dto.response.TaskResponse;
import com.resilientDev.TaskManagement.enums.TaskStatus;

public interface TaskService {

    TaskResponse createTask(
            CreateTaskRequest request
    );

    PageResponse<TaskResponse> getAllTasks(
            int page,
            int size,
            String sortBy,
            String sortDir,
            TaskStatus status);

    TaskResponse getTaskById(Long id);

    TaskResponse updateTask(
            Long id,
            UpdateTaskRequest request
    );

    TaskResponse updateTaskStatus(
            Long id,
            UpdateTaskStatusRequest request
    );

    void deleteTask(Long id);


}
