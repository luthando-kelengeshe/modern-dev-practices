package com.lsk.code.repo;

import com.lsk.code.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepo extends JpaRepository<Task, Long> {
    Task findByTitle (String title);
}
