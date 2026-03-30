package com.guptaji.taskManagementSystem.MAPPER;

import com.guptaji.taskManagementSystem.DTO.TaskResponseDTO;
import com.guptaji.taskManagementSystem.MODEL.Task;

public class TaskMapper {
    public static TaskResponseDTO taskResponseDTO(Task task) {
        TaskResponseDTO taskResponseDTO = new TaskResponseDTO();
        taskResponseDTO.setId(task.getId());
        taskResponseDTO.setTitle(task.getTitle());
        taskResponseDTO.setDescription(task.getDescription());
        taskResponseDTO.setStatus(task.getStatus());
        taskResponseDTO.setPriority(task.getPriority());
        taskResponseDTO.setCreatedAt(task.getCreatedAt());
        taskResponseDTO.setUpdatedAt(task.getUpdatedAt());
        taskResponseDTO.setCompletedTill(task.getCompletedTill());
        return taskResponseDTO;
    }
}