package com.resilientDev.TaskManagement.service.impl;

import com.resilientDev.TaskManagement.constants.AppConstants;
import com.resilientDev.TaskManagement.dto.request.CreateTaskRequest;
import com.resilientDev.TaskManagement.dto.request.UpdateTaskRequest;
import com.resilientDev.TaskManagement.dto.request.UpdateTaskStatusRequest;
import com.resilientDev.TaskManagement.dto.response.PageResponse;
import com.resilientDev.TaskManagement.dto.response.TaskResponse;
import com.resilientDev.TaskManagement.entity.Task;
import com.resilientDev.TaskManagement.enums.TaskStatus;
import com.resilientDev.TaskManagement.exception.BadRequestException;
import com.resilientDev.TaskManagement.exception.ResourceNotFoundException;
import com.resilientDev.TaskManagement.mapper.TaskMapper;
import com.resilientDev.TaskManagement.repository.TaskRepository;
import com.resilientDev.TaskManagement.service.TaskService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
@Slf4j
public class TaskServiceImpl
        implements TaskService {

    private final TaskRepository taskRepository;
    private final TaskMapper taskMapper;

    @Override
    public TaskResponse createTask(
            CreateTaskRequest request
    ) {

        log.info(
                "Creating new task with title={}",
                request.title()
        );

        Task task =
                taskMapper.toEntity(request);

        Task savedTask =
                taskRepository.save(task);

        log.info(
                "Task created successfully with id={}",
                savedTask.getId()
        );

        return taskMapper
                .toResponse(savedTask);
    }

    @Override
    public PageResponse<TaskResponse>
    getAllTasks(

            int page,
            int size,
            String sortBy,
            String sortDir,
            TaskStatus status
    ) {

        validateSortField(sortBy);

        Sort sort =
                sortDir.equalsIgnoreCase("asc")
                        ? Sort.by(sortBy)
                        .ascending()
                        : Sort.by(sortBy)
                        .descending();

        Pageable pageable =
                PageRequest.of(
                        page,
                        size,
                        sort
                );

        Page<Task> taskPage;

        if (status != null) {

            taskPage =
                    taskRepository.findByStatus(
                            status,
                            pageable
                    );

        } else {

            taskPage =
                    taskRepository.findAll(
                            pageable
                    );
        }

        List<TaskResponse> tasks =
                taskPage.getContent()
                        .stream()
                        .map(taskMapper::toResponse)
                        .toList();

        return new PageResponse<>(
                tasks,
                taskPage.getNumber(),
                taskPage.getSize(),
                taskPage.getTotalElements(),
                taskPage.getTotalPages(),
                taskPage.isLast()
        );
    }

    @Override
    public TaskResponse getTaskById(
            Long id
    ) {
        log.info(
                "Fetching task with id={}",
                id
        );
        Task task =
                findTaskById(id);
        log.info(
                "Task found with id={}",
                id
        );
        return taskMapper
                .toResponse(task);
    }

    @Override
    public TaskResponse updateTask(
            Long id,
            UpdateTaskRequest request
    ) {

        log.info(
                "Updating task with id={}",
                id
        );

        Task task =
                findTaskById(id);

        task.setTitle(request.title());
        task.setDescription(
                request.description()
        );

        Task updatedTask =
                taskRepository.save(task);

        log.info(
                "Task updated successfully with id={}",
                id
        );

        return taskMapper
                .toResponse(updatedTask);
    }

    @Override
    public TaskResponse updateTaskStatus(
            Long id,
            UpdateTaskStatusRequest request
    ) {

        log.info(
                "Updating task status for id={} to {}",
                id,
                request.status()
        );

        Task task =
                findTaskById(id);

        task.setStatus(
                request.status()
        );

        Task updatedTask =
                taskRepository.save(task);

        log.info(
                "Task status updated successfully for id={}",
                id
        );

        return taskMapper
                .toResponse(updatedTask);
    }

    @Override
    public void deleteTask(
            Long id
    ) {

        log.info(
                "Deleting task with id={}",
                id
        );

        Task task =
                findTaskById(id);

        taskRepository.delete(task);

        log.info(
                "Task deleted successfully with id={}",
                id
        );
    }

    private Task findTaskById(
            Long id
    ) {

        return taskRepository
                .findById(id)
                .orElseThrow(() -> {

                    log.warn(
                            "Task not found with id={}",
                            id
                    );

                    return new ResourceNotFoundException(
                            "Task not found with id: "
                                    + id
                    );
                });
    }

    private void validateSortField(
            String sortBy
    ) {
        if (!AppConstants
                .ALLOWED_SORT_FIELDS
                .contains(sortBy)) {

            throw new BadRequestException(
                    "Invalid sort field: "
                            + sortBy
            );
        }
    }
}


