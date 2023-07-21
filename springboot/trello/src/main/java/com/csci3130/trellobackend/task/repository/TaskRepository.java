package com.csci3130.trellobackend.task.repository;

import com.csci3130.trellobackend.task.model.TaskModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends JpaRepository<TaskModel, Integer> {
    TaskModel findBytaskid(int taskID);

    TaskModel findBystatus(String status);

    TaskModel findBylabel(String label);
}
