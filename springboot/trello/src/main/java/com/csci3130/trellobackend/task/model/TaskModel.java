package com.csci3130.trellobackend.task.model;

import com.csci3130.trellobackend.user.model.UserModel;

import javax.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
public class TaskModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Task_ID")
    private Long taskID;

    @Column(name = "Name")
    private String Name;

    @Column(name = "description")
    private String description;

    @Column(name = "CreateDate")
    private Date CreateDate;

    @Column(name = "DueDate")
    private Date DueDate;

    @Column(name = "status")
    private String status;

    @Column(name = "reporter")
    private String reporter;

    @Column(name = "Label")
    private String label;





    //Construction

    public TaskModel(Long task_ID, String name, String description, Date createDate, Date dueDate, String status, String reporter, String label, List<UserModel> users) {
        this.taskID = task_ID;
        this.Name = name;
        this.description = description;
        this.CreateDate = createDate;
        this.DueDate = dueDate;
        this.status = status;
        this.reporter = reporter;
        this.label = label;
    }

    public TaskModel() {
    }


    public Long getTask_ID() {
        return taskID;
    }

    public void setTask_ID(Long task_ID) {
        taskID = task_ID;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getCreate_Date() {
        return CreateDate;
    }

    public void setCreate_Date(Date create_Date) {
        CreateDate = create_Date;
    }

    public Date getDue_Date() {
        return DueDate;
    }

    public void setDue_Date(Date due_Date) {
        DueDate = due_Date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getReporter() {
        return reporter;
    }

    public void setReporter(String reporter) {
        this.reporter = reporter;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }
}
