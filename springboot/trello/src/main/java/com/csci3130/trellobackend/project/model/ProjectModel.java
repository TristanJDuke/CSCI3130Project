package com.csci3130.trellobackend.project.model;

import com.csci3130.trellobackend.board.model.BoardModel;
import com.csci3130.trellobackend.user.model.UserModel;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
    public class ProjectModel {

        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "projectid")
        @Id
        private int projectid;

        @Column(name = "projectName")
        private String projectName;

        @Column(name = "projectDescription")
        private String projectDescription;


    @OneToMany(targetEntity = UserModel.class,cascade = CascadeType.ALL)
    @JoinColumn(name = "assign_project_id", referencedColumnName = "projectid")
    List<UserModel> Users;

    @OneToMany(targetEntity = BoardModel.class, cascade = CascadeType.ALL)
    @JoinColumn(name = "assign_project_id", referencedColumnName = "projectid")
    List<BoardModel> Boards;



    //all args constructor
    public ProjectModel(int project_ID, String projectName, String projectDescription) {
        this. projectid = project_ID;
        this. projectName = projectName;
        this. projectDescription = projectDescription;
        this.Users = new ArrayList<>();
        this.Boards = new ArrayList<>();
    }

    //no arg constructor
    public ProjectModel() {
        this.Users = new ArrayList<>();
        this.Boards = new ArrayList<>();
    }


    //Getter and Setter

    public List<UserModel> getUsers() {
        return Users;
    }

    public void setUsers(List<UserModel> users) {
        Users = users;
    }

    public List<BoardModel> getBoards() {
        return Boards;
    }

    public void setBoards(List<BoardModel> boards) {this.Boards = boards;
    }

    public int getProject_ID() {
        return projectid;
    }

    public void setProject_ID(int project_ID) {this. projectid = project_ID;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {this. projectName = projectName;
    }

    public String getProjectDescription() {
        return projectDescription;
    }

    public void setProjectDescription(String projectDescription) {this. projectDescription = projectDescription;
    }

    public void addMember(UserModel user){
        Users.add(user);
    }

    public void addBoard(BoardModel board) {
        Boards.add(board);
    }
}
