package com.guptaji.taskManagementSystem.SERVICE;

import com.guptaji.taskManagementSystem.DTO.TaskDTO;
import com.guptaji.taskManagementSystem.DTO.TaskResponseDTO;
import com.guptaji.taskManagementSystem.MODEL.Priority;
import com.guptaji.taskManagementSystem.MODEL.Status;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.Map;

public interface TaskService {
    Page<TaskResponseDTO> getTasks(Pageable pageRequest, String username);

    TaskResponseDTO getTaskById(Long id, String username);

    Page<TaskResponseDTO> getTasksByStatus(Status status, Pageable pageRequest, String username);

    Page<TaskResponseDTO> searchTasks(String keyword, Pageable pageRequest, String username);

    Page<TaskResponseDTO> getTasksByCreatedAt(LocalDateTime startingDate, LocalDateTime endingDate, Pageable pageRequest, String username);

    Page<TaskResponseDTO> getTasksByCompletedTill(LocalDateTime startingDate, LocalDateTime endingDate, Pageable pageRequest, String username);

    TaskResponseDTO createTask(TaskDTO task, String username);

    Boolean deleteTaskById(Long id, String username);

    TaskResponseDTO updateTask(Long id, TaskDTO taskDTO, String username);

    Map<String, Object> countTasks(String username);

    Page<TaskResponseDTO> dueTasks(Pageable pageRequest, String username);

    Page<TaskResponseDTO> getTasksByPriority(Priority priority, Pageable pageRequest, String username);
}