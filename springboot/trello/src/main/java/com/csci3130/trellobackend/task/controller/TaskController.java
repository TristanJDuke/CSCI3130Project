package com.csci3130.trellobackend.task.controller;

import com.csci3130.trellobackend.task.model.TaskModel;
import com.csci3130.trellobackend.task.service.TaskService;
import com.csci3130.trellobackend.user.model.UserModel;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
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
    public List<UserModel> getUsersOfTask(@PathVariable int taskId)
    {
        return taskServiceImpl.getUsersOfTask(taskId);
    }

    @DeleteMapping("/delete/{taskId}")
    public void deleteTask(@PathVariable int taskId)
    {
        taskServiceImpl.deleteTask(taskId);
    }

    @PutMapping("/status")
    public String changeStatus(@RequestBody TaskStatusUpdateDTO taskStatusUpdateDTO) {
        int taskId = taskStatusUpdateDTO.getTaskId();
        String status = taskStatusUpdateDTO.getStatus();
        return taskServiceImpl.changeStatus(taskId, status);
    }

    @PutMapping("/date")
    public String changeDate(@RequestBody TaskStatusUpdateDTO taskStatusUpdateDTO) {
        int taskId = taskStatusUpdateDTO.getTaskId();
        Date duedate = taskStatusUpdateDTO.getDuedate();
        return taskServiceImpl.changeDate(taskId, duedate);
    }

    @PutMapping("/member")
    public String addMember(@RequestBody TaskStatusUpdateDTO taskStatusUpdateDTO) {
        int taskId = taskStatusUpdateDTO.getTaskId();
        String email = taskStatusUpdateDTO.getEmail();
        return taskServiceImpl.assignMemberToTask(taskId, email);
    }

    public static class TaskStatusUpdateDTO {
        private int taskId;

        private String status;

        @JsonFormat(shape=JsonFormat.Shape.STRING, pattern="yyyy-MM-dd")
        private Date duedate;

        private String email;

        public int getTaskId() {
            return taskId;
        }

        public void setTaskId(int taskId) {
            this.taskId = taskId;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public Date getDuedate() {
            return duedate;
        }

        public void setDuedate(Date duedate) {
            this.duedate = duedate;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }
    }
}
