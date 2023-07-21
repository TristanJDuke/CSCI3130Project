package com.csci3130.trellobackend.task.service.Implementation;

import com.csci3130.trellobackend.task.model.TaskModel;
import com.csci3130.trellobackend.task.repository.TaskRepository;
import com.csci3130.trellobackend.task.service.TaskService;
import com.csci3130.trellobackend.user.model.UserModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskServiceImplementation implements TaskService {
    TaskRepository taskRepository;

    @Autowired
    public TaskServiceImplementation(TaskRepository taskRepository) {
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
