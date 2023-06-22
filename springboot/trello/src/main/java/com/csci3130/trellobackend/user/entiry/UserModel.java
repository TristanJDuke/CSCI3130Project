package com.csci3130.trellobackend.user.entiry;

import com.csci3130.trellobackend.task.model.TaskModel;

import javax.persistence.*;
import java.util.List;

@Entity
public class UserModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "User_ID")
    private Long userID;

    @Column(name = "First_name")
    private String firstName;

    @Column(name = "Lirst_name")
    private String lastName;

    @Column(name = "email")
    private String email;

    @Column(name = "password")
    private String passWord;

    @OneToMany(targetEntity = TaskModel.class, cascade = CascadeType.ALL)
    @JoinColumn(name = "assigned_user_id", referencedColumnName = "user_id")
    List<TaskModel> Task;

    // All args constructor

    public UserModel(Long user_ID, String first_name, String last_name, String email, String password) {
        this.userID = user_ID;
        this.firstName = first_name;
        this.lastName = last_name;
        this.email = email;
        this.passWord = password;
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
        return userID;
    }

    public void setUser_ID(Long user_ID) {
        userID = user_ID;
    }

    public String getFirst_name() {
        return firstName;
    }

    public void setFirst_name(String first_name) {
        firstName = first_name;
    }

    public String getLast_name() {
        return lastName;
    }

    public void setLast_name(String last_name) {
        lastName = last_name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return passWord;
    }

    public void setPassword(String password) {
        this.passWord = password;
    }
}
