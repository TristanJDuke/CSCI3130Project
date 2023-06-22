package com.csci3130.trellobackend.task.model;

import com.csci3130.trellobackend.Comment.entity.CommentModel;
import com.csci3130.trellobackend.user.entiry.UserModel;

import javax.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
public class TaskModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Task_ID;

    private String Name;

    private String description;

    private Date Create_Date;

    private Date Due_Date;

    private String status;

    private String reporter;

    private String Label;




    @OneToMany(targetEntity = CommentModel.class, cascade = CascadeType.ALL)
    @JoinColumn(name = "comment_iD", referencedColumnName = "Comment_ID")
    List<CommentModel> Comment;





    //Construction

    public TaskModel(Long task_ID, String name, String description, Date create_Date, Date due_Date, String status, String reporter, String label, List<UserModel> users) {
        this.Name = name;
        this.description = description;
        this.Create_Date = create_Date;
        this.Due_Date = due_Date;
        this.status = status;
        this.reporter = reporter;
        this.Label = label;
    }

    public TaskModel() {
    }

    public List<CommentModel> getComment() {
        return Comment;
    }

    public void setComment(List<CommentModel> comment) {
        Comment = comment;
    }

    public Long getTask_ID() {
        return Task_ID;
    }

    public void setTask_ID(Long task_ID) {
        Task_ID = task_ID;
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
        return Create_Date;
    }

    public void setCreate_Date(Date create_Date) {
        Create_Date = create_Date;
    }

    public Date getDue_Date() {
        return Due_Date;
    }

    public void setDue_Date(Date due_Date) {
        Due_Date = due_Date;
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
        return Label;
    }

    public void setLabel(String label) {
        Label = label;
    }
}
