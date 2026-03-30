package com.guptaji.taskManagementSystem.CONTROLLER;

import com.guptaji.taskManagementSystem.DTO.TaskDTO;
import com.guptaji.taskManagementSystem.DTO.TaskResponseDTO;
import com.guptaji.taskManagementSystem.MODEL.Priority;
import com.guptaji.taskManagementSystem.MODEL.Status;
import com.guptaji.taskManagementSystem.SERVICE.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.Map;

@RestController
public class TaskController {
    @Autowired
    private TaskService taskService;

    @GetMapping("/getTasks")
    public ResponseEntity<Page<TaskResponseDTO>> getTasks(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size, Principal principal) {
        Pageable pageRequest = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"));
        return ResponseEntity.ok(taskService.getTasks(pageRequest, principal.getName()));
    }

    @GetMapping("/getTask/{id}")
    public ResponseEntity<TaskResponseDTO> getTasksById(@PathVariable Long id, Principal principal) {
        return ResponseEntity.ok(taskService.getTaskById(id, principal.getName()));
    }

    @GetMapping("/getTasks/by-status/{status}")
    public ResponseEntity<Page<TaskResponseDTO>> getTasksByStatus(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size, @PathVariable Status status, Principal principal) {
        Pageable pageRequest = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"));
        return ResponseEntity.ok(taskService.getTasksByStatus(status, pageRequest, principal.getName()));
    }

    @GetMapping("/searchTasks")
    public ResponseEntity<Page<TaskResponseDTO>> searchTasks(@RequestParam String keyword, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size, Principal principal) {
        Pageable pageRequest = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"));
        return ResponseEntity.ok(taskService.searchTasks(keyword, pageRequest, principal.getName()));
    }

    @GetMapping("/getTasks/createdAt")
    public ResponseEntity<Page<TaskResponseDTO>> getTasksByCreatedAt(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startingDate, @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endingDate, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size, Principal principal) {
        if (startingDate.isAfter(endingDate)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Starting Date Cannot Be After Ending Date");
        }
        Pageable pageRequest = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"));
        return ResponseEntity.ok(taskService.getTasksByCreatedAt(startingDate, endingDate, pageRequest, principal.getName()));
    }

    @GetMapping("/getTasks/completedTill")
    public ResponseEntity<Page<TaskResponseDTO>> getTasksByCompletedTill(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startingDate, @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endingDate, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size, Principal principal) {
        if (startingDate.isAfter(endingDate)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Starting Date Cannot Be After Ending Date");
        }
        Pageable pageRequest = PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, "completedTill"));
        return ResponseEntity.ok(taskService.getTasksByCompletedTill(startingDate, endingDate, pageRequest, principal.getName()));
    }

    @PostMapping("/createTask")
    public ResponseEntity<TaskResponseDTO> createTask(@RequestBody TaskDTO task, Principal principal) {
        return ResponseEntity.ok(taskService.createTask(task, principal.getName()));
    }

    @DeleteMapping("/deleteTask/{id}")
    public ResponseEntity<Boolean> deleteTaskById(@PathVariable Long id, Principal principal) {
        return ResponseEntity.ok(taskService.deleteTaskById(id, principal.getName()));
    }

    @PatchMapping("/updateTask/{id}")
    public ResponseEntity<TaskResponseDTO> updateTask(@PathVariable Long id, @RequestBody TaskDTO taskDTO, Principal principal) {
        return ResponseEntity.ok(taskService.updateTask(id, taskDTO, principal.getName()));
    }

    @GetMapping("/countTasks")
    public ResponseEntity<Map<String, Object>> countTasks(Principal principal) {
        return ResponseEntity.ok(taskService.countTasks(principal.getName()));
    }

    @GetMapping("/dueTasks")
    public ResponseEntity<Page<TaskResponseDTO>> dueTasks(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size, Principal principal) {
        Pageable pageRequest = PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, "completedTill"));
        return ResponseEntity.ok(taskService.dueTasks(pageRequest, principal.getName()));
    }

    @GetMapping("/getTasks/by-priority/{priority}")
    public ResponseEntity<Page<TaskResponseDTO>> getTasksByPriority(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size, @PathVariable Priority priority, Principal principal) {
        Pageable pageRequest = PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, "completedTill"));
        return ResponseEntity.ok(taskService.getTasksByPriority(priority, pageRequest, principal.getName()));
    }
}