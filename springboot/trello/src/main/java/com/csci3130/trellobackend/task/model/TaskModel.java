package com.csci3130.trellobackend.task.model;

import com.csci3130.trellobackend.user.model.UserModel;
import com.fasterxml.jackson.annotation.JsonFormat;

import javax.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
public class TaskModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "taskid")
    private int taskid;

    @Column(name = "Name")
    private String Name;

    @Column(name = "description")
    private String description;

    @JsonFormat(shape=JsonFormat.Shape.STRING, pattern="yyyy-MM-dd")
    @Column(name = "CreateDate")
    private Date CreateDate;

    @JsonFormat(shape=JsonFormat.Shape.STRING, pattern="yyyy-MM-dd")
    @Column(name = "DueDate")
    private Date DueDate;

    @Column(name = "status")
    private String status;

    @Column(name = "reporter")
    private String reporter;

    @Column(name = "Label")
    private String label;

    @Column(name = "assignedMemberId")
    private Long assignedMemberId;





    //Construction

    public TaskModel(int task_ID, Long assignedMemberId, String name, String description, Date createDate, Date dueDate, String status, String reporter, String label, List<UserModel> users) {
        this.taskid = task_ID;
        this.assignedMemberId = assignedMemberId;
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


    public int getTask_ID() {
        return taskid;
    }

    public void setTask_ID(int task_ID) {
        taskid = task_ID;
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

    public Long getAssignedMemberId() {
        return assignedMemberId;
    }

    public void setAssignedMemberId(Long assignedMemberId) {
        this.assignedMemberId = assignedMemberId;
    }
}
