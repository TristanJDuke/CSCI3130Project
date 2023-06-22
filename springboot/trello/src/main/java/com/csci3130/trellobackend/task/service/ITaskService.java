package com.csci3130.trellobackend.task.service;

import com.csci3130.trellobackend.task.model.TaskModel;
import com.csci3130.trellobackend.user.entiry.UserModel;

import java.util.List;

public interface ITaskService {
    TaskModel createTask(TaskModel taskModel);

    TaskModel findTaskByID(Long taskId);

    List<UserModel> getUsersOfTask(Long taskId);

    void deleteTask(Long taskId);

    List<TaskModel> getAllTasks();
}
