package com.csci3130.trellobackend.user.entiry;

import com.csci3130.trellobackend.task.model.TaskModel;

import javax.persistence.*;
import java.util.List;

@Entity
public class UserModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "User_ID")
    private Long User_ID;

    @Column(name = "First_name")
    private String First_name;

    @Column(name = "Lirst_name")
    private String Last_name;

    @Column(name = "email")
    private String email;

    @Column(name = "password")
    private String password;

    @OneToMany(targetEntity = TaskModel.class, cascade = CascadeType.ALL)
    @JoinColumn(name = "assigned_user_id", referencedColumnName = "user_id")
    List<TaskModel> Task;

    // All args constructor

    public UserModel(Long user_ID, String first_name, String last_name, String email, String password) {
        this.User_ID = user_ID;
        this.First_name = first_name;
        this.Last_name = last_name;
        this.email = email;
        this.password = password;
    }

    // No args constructor

    public UserModel() {

    }

    // Getters and setters

    public List<TaskModel> getTask() {
        return Task;
    }

    public void setTask(List<TaskModel> Task) {
        this.Task = Task;
    }

    public Long getUser_ID() {
        return User_ID;
    }

    public void setUser_ID(Long user_ID) {
        User_ID = user_ID;
    }

    public String getFirst_name() {
        return First_name;
    }

    public void setFirst_name(String first_name) {
        First_name = first_name;
    }

    public String getLast_name() {
        return Last_name;
    }

    public void setLast_name(String last_name) {
        Last_name = last_name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
