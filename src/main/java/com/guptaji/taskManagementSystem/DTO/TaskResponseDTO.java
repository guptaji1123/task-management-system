package com.guptaji.taskManagementSystem.DTO;

import com.guptaji.taskManagementSystem.MODEL.Priority;
import com.guptaji.taskManagementSystem.MODEL.Status;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TaskResponseDTO {
    private Long id;
    private String title;
    private String description;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime completedTill;
    private Status status;
    private Priority priority;
}