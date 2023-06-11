package com.csci3130.trellobackend.task.repostiry;

import com.csci3130.trellobackend.task.model.TaskModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;

@Repository
public interface TaskRepository extends JpaRepository<TaskModel, Long> {

    TaskModel findByTask_ID(String Task_ID);

    TaskModel findByName(String Name);

    TaskModel findByDue_Date(Date Due_Date);
}
