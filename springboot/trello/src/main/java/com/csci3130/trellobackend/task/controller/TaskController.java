package com.csci3130.trellobackend.task.controller;

import com.csci3130.trellobackend.task.model.TaskModel;
import com.csci3130.trellobackend.task.service.TaskService;
import com.csci3130.trellobackend.user.model.UserModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/task")
public class    TaskController
{
    private final TaskService taskServiceImpl;

    @Autowired
    public TaskController(TaskService taskServiceImpl){
        this.taskServiceImpl = taskServiceImpl;
    }

    @PostMapping("/save")
    public TaskModel createTask(@RequestBody TaskModel taskModel)
    {
        return taskServiceImpl.createTask(taskModel);
    }

    @GetMapping("/get_all")
    public List<TaskModel> getAllTasks()
    {
        return taskServiceImpl.getAllTasks();
    }

    @GetMapping("/get_users/{taskId}")
    public List<UserModel> getUsersOfTask(@PathVariable Long taskId)
    {
        return taskServiceImpl.getUsersOfTask(taskId);
    }

    @DeleteMapping("/delete/{taskId}")
    public void deleteTask(@PathVariable Long taskId)
    {
        taskServiceImpl.deleteTask(taskId);
    }
}
