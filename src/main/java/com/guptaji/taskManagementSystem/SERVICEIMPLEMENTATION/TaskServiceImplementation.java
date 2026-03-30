package com.guptaji.taskManagementSystem.SERVICEIMPLEMENTATION;

import com.guptaji.taskManagementSystem.DTO.TaskDTO;
import com.guptaji.taskManagementSystem.DTO.TaskResponseDTO;
import com.guptaji.taskManagementSystem.MAPPER.TaskMapper;
import com.guptaji.taskManagementSystem.MODEL.Priority;
import com.guptaji.taskManagementSystem.MODEL.Status;
import com.guptaji.taskManagementSystem.MODEL.Task;
import com.guptaji.taskManagementSystem.MODEL.User;
import com.guptaji.taskManagementSystem.REPOSITORY.TaskRepository;
import com.guptaji.taskManagementSystem.REPOSITORY.UserRepository;
import com.guptaji.taskManagementSystem.SERVICE.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class TaskServiceImplementation implements TaskService {
    @Autowired
    private TaskRepository taskRepository;
    @Autowired
    private UserRepository userRepository;

    @Override
    public Page<TaskResponseDTO> getTasks(Pageable pageRequest, String username) {
        User user = userRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException(username));
        return taskRepository.findByUser(pageRequest, user).map(TaskMapper::taskResponseDTO);
    }

    @Override
    @Cacheable(cacheNames = "task", key = "#id + ':' + #username")
    public TaskResponseDTO getTaskById(Long id, String username) {
        User user = userRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException(username));
        return taskRepository.findByIdAndUser(id, user).map(TaskMapper::taskResponseDTO)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Task Not Found With ID: " + id));
    }

    @Override
    public Page<TaskResponseDTO> getTasksByStatus(Status status, Pageable pageRequest, String username) {
        User user = userRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException(username));
        return taskRepository.findByStatusAndUser(status, pageRequest, user).map(TaskMapper::taskResponseDTO);
    }

    @Override
    public Page<TaskResponseDTO> searchTasks(String keyword, Pageable pageRequest, String username) {
        User user = userRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException(username));
        return taskRepository.findByTitleContainingIgnoreCaseAndUser(keyword, pageRequest, user)
                .map(TaskMapper::taskResponseDTO);
    }

    @Override
    public Page<TaskResponseDTO> getTasksByCreatedAt(LocalDateTime startingDate, LocalDateTime endingDate,
            Pageable pageRequest, String username) {
        User user = userRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException(username));
        return taskRepository.findByCreatedAtBetweenAndUser(startingDate, endingDate, pageRequest, user)
                .map(TaskMapper::taskResponseDTO);
    }

    @Override
    public Page<TaskResponseDTO> getTasksByCompletedTill(LocalDateTime startingDate, LocalDateTime endingDate,
            Pageable pageRequest, String username) {
        User user = userRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException(username));
        return taskRepository.findByCompletedTillBetweenAndUser(startingDate, endingDate, pageRequest, user)
                .map(TaskMapper::taskResponseDTO);
    }

    @Override
    @Caching(put = { @CachePut(cacheNames = "task", key = "#result.id + ':' + #username") }, evict = {
            @CacheEvict(cacheNames = "taskCounts", allEntries = true) })
    public TaskResponseDTO createTask(TaskDTO task, String username) {
        User user = userRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException(username));
        Task newTask = new Task();
        newTask.setTitle(task.getTitle());
        newTask.setDescription(task.getDescription());
        newTask.setCreatedAt(LocalDateTime.now());
        newTask.setCompletedTill(task.getCompletedTill());
        newTask.setStatus(task.getStatus());
        newTask.setPriority(task.getPriority());
        newTask.setUser(user);
        Task savedTask = taskRepository.save(newTask);
        return TaskMapper.taskResponseDTO(savedTask);
    }

    @Override
    @Caching(evict = { @CacheEvict(cacheNames = "task", key = "#id + ':' + #username"),
            @CacheEvict(cacheNames = "taskCounts", allEntries = true) })
    public Boolean deleteTaskById(Long id, String username) {
        User user = userRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException(username));
        Task task = taskRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Task Not Found With ID: " + id));
        taskRepository.delete(task);
        return true;
    }

    @Override
    @Caching(put = { @CachePut(cacheNames = "task", key = "#result.id + ':' + #username") }, evict = {
            @CacheEvict(cacheNames = "taskCounts", allEntries = true) })
    public TaskResponseDTO updateTask(Long id, TaskDTO taskDTO, String username) {
        User user = userRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException(username));
        Task task = taskRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Task Not Found With ID: " + id));
        boolean isUpdated = false;
        if (taskDTO.getTitle() != null && !taskDTO.getTitle().equals(task.getTitle())) {
            task.setTitle(taskDTO.getTitle());
            isUpdated = true;
        }
        if (taskDTO.getDescription() != null && !taskDTO.getDescription().equals(task.getDescription())) {
            task.setDescription(taskDTO.getDescription());
            isUpdated = true;
        }
        if (taskDTO.getStatus() != null && taskDTO.getStatus() != task.getStatus()) {
            task.setStatus(taskDTO.getStatus());
            isUpdated = true;
            if (taskDTO.getStatus() == Status.FINISHED) {
                task.setCompletedTill(LocalDateTime.now());
            }
        }
        if (taskDTO.getCompletedTill() != null && !taskDTO.getCompletedTill().equals(task.getCompletedTill())) {
            task.setCompletedTill(taskDTO.getCompletedTill());
            isUpdated = true;
        }
        if (taskDTO.getPriority() != null && !taskDTO.getPriority().equals(task.getPriority())) {
            task.setPriority(taskDTO.getPriority());
            isUpdated = true;
        }
        if (!isUpdated) {
            throw new ResponseStatusException(HttpStatus.NOT_MODIFIED, "No Fields Were Updated");
        }
        task.setUpdatedAt(LocalDateTime.now());
        Task updatedTask = taskRepository.save(task);
        return TaskMapper.taskResponseDTO(updatedTask);
    }

    @Override
    @Cacheable(cacheNames = "taskCounts", key = "#username")
    public Map<String, Object> countTasks(String username) {
        User user = userRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException(username));
        Map<String, Long> statusCounts = taskRepository.countByStatus(user).stream().collect(Collectors.toMap(
                row -> row[0].toString(),
                row -> (Long) row[1]));
        Map<String, Long> priorityCounts = taskRepository.countByPriority(user)
                .stream()
                .collect(Collectors.toMap(
                        row -> row[0].toString(),
                        row -> (Long) row[1]));
        long total = taskRepository.countByUser(user);
        Map<String, Object> response = new HashMap<>();
        response.put("Status Count", statusCounts);
        response.put("Priority Count", priorityCounts);
        response.put("Total", total);
        return response;
    }

    @Override
    public Page<TaskResponseDTO> dueTasks(Pageable pageRequest, String username) {
        User user = userRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException(username));
        return taskRepository
                .findByCompletedTillBeforeAndStatusNotAndUser(LocalDateTime.now(), Status.FINISHED, pageRequest, user)
                .map(TaskMapper::taskResponseDTO);
    }

    @Override
    public Page<TaskResponseDTO> getTasksByPriority(Priority priority, Pageable pageRequest, String username) {
        User user = userRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException(username));
        return taskRepository.findByPriorityAndUser(priority, pageRequest, user).map(TaskMapper::taskResponseDTO);
    }
}