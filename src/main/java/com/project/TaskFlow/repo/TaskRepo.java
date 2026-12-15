package com.project.TaskFlow.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.TaskFlow.model.Task;

@Repository
public interface TaskRepo extends JpaRepository<Task, Integer> {

}
