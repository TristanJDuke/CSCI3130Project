package com.csci3130.trellobackend.task.repostiry;

import com.csci3130.trellobackend.Board.entity.BoardModel;
import com.csci3130.trellobackend.task.model.TaskModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;

@Repository
public interface TaskRepository extends JpaRepository<TaskModel, Long> {
    TaskModel findBytaskID(Long taskID);

    TaskModel findBystatus(String status);

    TaskModel findBylabel(String label);
}
