package com.guptaji.taskManagementSystem.DTO;

import com.guptaji.taskManagementSystem.MODEL.Priority;
import com.guptaji.taskManagementSystem.MODEL.Status;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskDTO {
    private String title;
    private String description;
    private LocalDateTime completedTill;
    private Status status;
    private Priority priority;
}