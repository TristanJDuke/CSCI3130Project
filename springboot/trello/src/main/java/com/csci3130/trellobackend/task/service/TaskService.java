package com.csci3130.trellobackend.task.service;

import com.csci3130.trellobackend.task.model.TaskModel;
import com.csci3130.trellobackend.user.model.UserModel;

import java.util.Date;
import java.util.List;

public interface TaskService {
    TaskModel createTask(TaskModel taskModel);

    TaskModel findTaskByID(int taskId);

    List<UserModel> getUsersOfTask(int taskId);

    void deleteTask(int taskId);

    List<TaskModel> getAllTasks();

    String changeStatus(int taskid, String status);

    String changeDate(int taskId, Date duedate);

    String assignMemberToTask(int taskId, String email);
}
