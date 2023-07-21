package com.trello.task.controller;

import com.csci3130.trellobackend.task.controller.TaskController;
import com.csci3130.trellobackend.task.model.TaskModel;
import com.csci3130.trellobackend.task.service.TaskService;
import com.csci3130.trellobackend.user.model.UserModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class TaskControllerTest {

    int genericID = 1;
    @Mock
    private TaskService taskService;

    @InjectMocks
    private TaskController taskController;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    public void CreateTaskTest(){
        TaskModel taskModel = new TaskModel();
        taskModel.setTask_ID((long) genericID);

        when(taskService.createTask(any(TaskModel.class))).thenReturn(taskModel);
        TaskModel resultTask = taskController.createTask(taskModel);

        assertEquals(taskModel.getTask_ID(), resultTask.getTask_ID());
    }

    @Test
    public void GetAllTasksTest() {
        List<TaskModel> tasks = new ArrayList<>();
        TaskModel task1 = new TaskModel();
        task1.setTask_ID((long) genericID);
        tasks.add(task1);

        TaskModel task2 = new TaskModel();
        task2.setTask_ID((long) genericID+1);
        tasks.add(task2);

        when(taskService.getAllTasks()).thenReturn(tasks);

        List<TaskModel> resultTasks = taskController.getAllTasks();

        assertEquals(tasks.size(), resultTasks.size());
        assertEquals(task1.getTask_ID(), resultTasks.get(0).getTask_ID());
        assertEquals(task2.getTask_ID(), resultTasks.get(1).getTask_ID());
    }

    @Test
    public void GetUsersOfTaskTest() {
        List<UserModel> users = new ArrayList<>();
        UserModel user1 = new UserModel();
        user1.setUserID((long) genericID);
        users.add(user1);

        UserModel user2 = new UserModel();
        user2.setUserID((long) genericID+1);
        users.add(user2);

        doReturn(users).when(taskService).getUsersOfTask((long) genericID);

        List<UserModel> resultUsers = taskController.getUsersOfTask((long) genericID);

        assertEquals(users.size(), resultUsers.size());
        assertEquals(user1.getUserID(), resultUsers.get(0).getUserID());
        assertEquals(user2.getUserID(), resultUsers.get(1).getUserID());
    }

    @Test
    public void DeleteTaskTest() {
        TaskModel taskModel = new TaskModel();
        taskModel.setTask_ID((long) genericID);
        taskController.createTask(taskModel);

        assertEquals(1,taskService.getAllTasks().size());

        taskController.deleteTask((long) genericID);

        assertEquals(0,taskService.getAllTasks().size());

    }

}

