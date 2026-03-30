package com.guptaji.taskManagementSystem.REPOSITORY;

import com.guptaji.taskManagementSystem.MODEL.Priority;
import com.guptaji.taskManagementSystem.MODEL.Status;
import com.guptaji.taskManagementSystem.MODEL.Task;
import com.guptaji.taskManagementSystem.MODEL.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface TaskRepository extends JpaRepository<Task, Long> {
    Page<Task> findByUser(Pageable pageRequest, User user);

    Optional<Task> findByIdAndUser(Long id, User user);

    Page<Task> findByStatusAndUser(Status status, Pageable pageRequest, User user);

    Page<Task> findByTitleContainingIgnoreCaseAndUser(String keyword, Pageable pageRequest, User user);

    Page<Task> findByCreatedAtBetweenAndUser(LocalDateTime startingDate, LocalDateTime endingDate, Pageable pageRequest, User user);

    Page<Task> findByCompletedTillBetweenAndUser(LocalDateTime startingDate, LocalDateTime endingDate, Pageable pageRequest, User user);

    @Query("SELECT t.status, COUNT(t) FROM Task t WHERE t.user = :user GROUP BY t.status")
    List<Object[]> countByStatus(User user);

    @Query("SELECT t.priority, COUNT(t) FROM Task t WHERE t.user = :user GROUP BY t.priority")
    List<Object[]> countByPriority(User user);

    Long countByUser(User user);

    Page<Task> findByCompletedTillBeforeAndStatusNotAndUser(LocalDateTime time, Status status, Pageable pageRequest, User user);

    Page<Task> findByPriorityAndUser(Priority priority, Pageable pageRequest, User user);
}