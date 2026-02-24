package com.shreya.taskapi.repository;

import com.shreya.taskapi.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {

    Long id(Long id);
}
