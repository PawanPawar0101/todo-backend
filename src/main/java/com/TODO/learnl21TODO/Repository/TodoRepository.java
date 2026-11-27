package com.TODO.learnl21TODO.Repository;

import com.TODO.learnl21TODO.Entity.Priority;
import com.TODO.learnl21TODO.Entity.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TodoRepository extends JpaRepository<Todo, Long> {
    List<Todo> findByTrashedFalseAndDeletedFalse();
    List<Todo> findByIsCompletedFalseAndTrashedFalseAndDeletedFalse();
    List<Todo> findByTrashedTrueAndDeletedFalse();
    List<Todo> findByPriorityAndTrashedFalseAndDeletedFalse(Priority priority);
    List<Todo> findByIsCompletedFalseAndTrashedFalseAndDeletedFalseAndDeadlineBefore(LocalDateTime now);
}