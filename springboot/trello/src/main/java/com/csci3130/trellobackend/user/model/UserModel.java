package com.csci3130.trellobackend.user.model;

import com.csci3130.trellobackend.project.model.ProjectModel;
import com.csci3130.trellobackend.task.model.TaskModel;
import com.csci3130.trellobackend.user.repository.UserRepository;

import javax.persistence.*;
import java.util.List;

@Entity
public class UserModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "userID")
    private Long userID;

    @Column(name = "firstName")
    private String firstName;

    @Column(name = "lastName")
    private String lastName;

    @Column(name = "email")
    private String email;

    @Column(name = "password")
    private String password;

    @Column(name = "safequestion")
    private String safequestion;

    @OneToMany(targetEntity = TaskModel.class, cascade = CascadeType.ALL)
    @JoinColumn(name = "assigned_userID", referencedColumnName = "userID")
    List<TaskModel> Task;

    @OneToMany(targetEntity = ProjectModel.class, cascade = CascadeType.ALL)
    @JoinColumn(name = "assign_user_id", referencedColumnName = "userID")
    private List<ProjectModel> projects;


    // All args constructor

    public UserModel(Long userID, String firstName, String lastName, String email, String password, String safequestion) {
        this.userID = userID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.safequestion = safequestion;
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

    public Long getUserID() {
        return userID;
    }

    public void setUserID(Long userID) {
        this.userID = userID;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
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

    public String getSafequestion() {
        return safequestion;
    }

    public void setSafequestion(String safequestion) {
        this.safequestion = safequestion;
    }

    public List<ProjectModel> getProjects() {
        return projects;
    }

    public void setProjects(List<ProjectModel> projects) {
        this.projects = projects;
    }



}
