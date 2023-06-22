package com.csci3130.trellobackend.task.service;

import com.csci3130.trellobackend.task.model.TaskModel;
import com.csci3130.trellobackend.task.repostiry.TaskRepository;
import com.csci3130.trellobackend.user.entiry.UserModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskServiceImpl implements ITaskService {
    TaskRepository taskRepository;

    @Autowired
    public TaskServiceImpl(TaskRepository taskRepository) {
        this.taskRepository=taskRepository;
    }

    @Override
    public TaskModel createTask(TaskModel taskModel)
    {
        return taskRepository.save(taskModel);
    }

    @Override
    public TaskModel findTaskByID(Long taskId)
    {
        TaskModel taskModel = null;

        Optional<TaskModel> optionalTaskModel=  taskRepository.findById(taskId);
        if(optionalTaskModel.isPresent())
        {
            taskModel=optionalTaskModel.get();
        }

        return taskModel;
    }

    @Override
    public List<UserModel> getUsersOfTask(Long taskId) {
        return null;
    }

    @Override
    public void deleteTask(Long taskId)
    {
        taskRepository.deleteById(taskId);
    }

    @Override
    public List<TaskModel> getAllTasks()
    {
        return taskRepository.findAll();
    }
}
