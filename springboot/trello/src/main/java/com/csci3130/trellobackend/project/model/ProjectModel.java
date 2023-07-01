package com.csci3130.trellobackend.project.model;

import com.csci3130.trellobackend.board.model.BoardModel;
import com.csci3130.trellobackend.user.model.UserModel;

import javax.persistence.*;
import java.util.List;

@Entity
    public class ProjectModel {


        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "project_ID")
        private int projectID;

        @Column(name = "projectName")
        private String projectName;

        @Column(name = "projectDescription")
        private String projectDescription;


    @OneToMany(targetEntity = UserModel.class,cascade = CascadeType.ALL)
    @JoinColumn(name = "assign_project_id", referencedColumnName = "project_id")
    List<UserModel> Users;

    @OneToMany(targetEntity = BoardModel.class, cascade = CascadeType.ALL)
    @JoinColumn(name = "assign_project_id", referencedColumnName = "project_id")
    List<BoardModel> Boards;



    //all args constructor
    public ProjectModel(int project_ID, String projectName, String projectDescription) {
        this. projectID = project_ID;
        this. projectName = projectName;
        this. projectDescription = projectDescription;
    }

    //no arg constructor
    public ProjectModel() {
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
        return projectID;
    }

    public void setProject_ID(int project_ID) {this. projectID = project_ID;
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
