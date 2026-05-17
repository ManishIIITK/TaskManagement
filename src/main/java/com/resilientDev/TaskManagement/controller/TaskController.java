package com.resilientDev.TaskManagement.controller;

import com.resilientDev.TaskManagement.constants.AppConstants;
import com.resilientDev.TaskManagement.dto.request.CreateTaskRequest;
import com.resilientDev.TaskManagement.dto.request.UpdateTaskRequest;
import com.resilientDev.TaskManagement.dto.request.UpdateTaskStatusRequest;
import com.resilientDev.TaskManagement.dto.response.PageResponse;
import com.resilientDev.TaskManagement.dto.response.TaskResponse;
import com.resilientDev.TaskManagement.enums.TaskStatus;
import com.resilientDev.TaskManagement.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TaskResponse createTask(
            @Valid
            @RequestBody
            CreateTaskRequest request
    ) {

        return taskService
                .createTask(request);
    }

    @GetMapping
    public PageResponse<TaskResponse>
    getAllTasks(

            @RequestParam(
                    defaultValue =
                            AppConstants
                                    .DEFAULT_PAGE_NUMBER
            )
            int page,

            @RequestParam(
                    defaultValue =
                            AppConstants
                                    .DEFAULT_PAGE_SIZE
            )
            int size,

            @RequestParam(
                    defaultValue =
                            AppConstants
                                    .DEFAULT_SORT_BY
            )
            String sortBy,

            @RequestParam(
                    defaultValue =
                            AppConstants
                                    .DEFAULT_SORT_DIRECTION
            )
            String sortDir,

            @RequestParam(
                    required = false
            )
            TaskStatus status
    ) {

        return taskService.getAllTasks(
                page,
                size,
                sortBy,
                sortDir,
                status
        );
    }

    @GetMapping("/{id}")
    public TaskResponse getTaskById(
            @PathVariable Long id
    ) {

        return taskService
                .getTaskById(id);
    }

    @PutMapping("/{id}")
    public TaskResponse updateTask(
            @PathVariable Long id,

            @Valid
            @RequestBody
            UpdateTaskRequest request
    ) {

        return taskService
                .updateTask(id, request);
    }

    @PatchMapping("/{id}/status")
    public TaskResponse updateTaskStatus(
            @PathVariable Long id,

            @Valid
            @RequestBody
            UpdateTaskStatusRequest request
    ) {

        return taskService
                .updateTaskStatus(
                        id,
                        request
                );
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTask(
            @PathVariable Long id
    ) {

        taskService.deleteTask(id);
    }
}
