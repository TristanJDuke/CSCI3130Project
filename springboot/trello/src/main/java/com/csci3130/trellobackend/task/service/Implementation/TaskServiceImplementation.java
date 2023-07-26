package com.csci3130.trellobackend.task.service.Implementation;

import com.csci3130.trellobackend.task.model.TaskModel;
import com.csci3130.trellobackend.task.repository.TaskRepository;
import com.csci3130.trellobackend.task.service.TaskService;
import com.csci3130.trellobackend.user.model.UserModel;
import com.csci3130.trellobackend.user.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class TaskServiceImplementation implements TaskService {
    TaskRepository taskRepository;

    UserRepository userRepository;

    @Autowired
    public TaskServiceImplementation(TaskRepository taskRepository, UserRepository userRepository) {

        this.taskRepository=taskRepository;
        this.userRepository = userRepository;
    }

    @Override
    public TaskModel createTask(TaskModel taskModel)
    {
        return taskRepository.save(taskModel);
    }

    @Override
    public TaskModel findTaskByID(int taskId)
    {
        TaskModel taskModel = null;

        Optional<TaskModel> optionalTaskModel= Optional.ofNullable(taskRepository.findBytaskid(taskId));
        if(optionalTaskModel.isPresent())
        {
            taskModel=optionalTaskModel.get();
        }

        return taskModel;
    }

    @Override
    public List<UserModel> getUsersOfTask(int taskId) {
        return null;
    }

    @Override
    public void deleteTask(int taskId)
    {
        taskRepository.deleteById(taskId);
    }

    @Override
    public List<TaskModel> getAllTasks()
    {
        return taskRepository.findAll();
    }

    public String changeStatus(int taskid, String status) {
        try{
            TaskModel task = taskRepository.findBytaskid(taskid);
            task.setStatus(status);
            taskRepository.save(task);
            return "Successfully change status.";
        }catch(NullPointerException e) {
            return "Error! Null task object";
        }
    }

    public String changeDate(int taskid, Date date) {
        try{
            TaskModel task = taskRepository.findBytaskid(taskid);
            task.setDue_Date(date);
            taskRepository.save(task);
            return "Successfully change date.";
        }catch(NullPointerException e){
            return "Error! Null task object";
        }
    }

    @Override
    public String assignMemberToTask(int taskId, String email) {
        try{
            TaskModel task = findTaskByID(taskId);

            if (task != null) {
                try{
                    UserModel member = userRepository.findByEmail(email);
                    Long memberId = member.getUserID();

                    if (member != null) {
                        task.setAssignedMemberId(memberId);
                        taskRepository.save(task);
                        return "Successfully adding member to task.";
                    } else{
                        return "Fail to adding member. User is not exist!";
                    }
                }catch (NullPointerException e){
                    return "Fail to adding member. User is not exist!";
                }
            }else{
                return "Fail to adding member. Task is not exist!";
            }
        }catch(NullPointerException e){
            return "Fail to adding member. task is not exist!";
        }
        }
}
