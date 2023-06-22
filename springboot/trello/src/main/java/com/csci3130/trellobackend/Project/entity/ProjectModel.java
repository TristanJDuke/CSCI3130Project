package com.csci3130.trellobackend.Project.entity;

import com.csci3130.trellobackend.Board.entity.BoardModel;
import com.csci3130.trellobackend.Membership.entiry.MembershipModel;

import javax.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
    public class ProjectModel {


        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "Project_ID")
        private Long projectID;

        @Column(name = "Project_Name")
        private String projectName;

        @Column(name = "Project_Description")
        private String projectDescription;

        @Column(name = "Create_Date")
        private Date createDate;


    @OneToMany(targetEntity = MembershipModel.class, cascade = CascadeType.ALL)
    @JoinColumn(name = "assign_project_id", referencedColumnName = "project_id")
    List<MembershipModel> Membership;

    @OneToMany(targetEntity = BoardModel.class, cascade = CascadeType.ALL)
    @JoinColumn(name = "assign_project_id", referencedColumnName = "project_id")
    List<BoardModel> Boards;



    //all args constructor
    public ProjectModel(Long project_ID, String project_Name, String project_Description, Date create_Date) {
        projectID = project_ID;
        projectName = project_Name;
        projectDescription = project_Description;
        createDate = create_Date;
    }

    //no arg constructor
    public ProjectModel() {
    }


    //Getter and Setter

    public List<MembershipModel> getMembership() {
        return Membership;
    }

    public void setMembership(List<MembershipModel> membership) {
        Membership = membership;
    }

    public List<BoardModel> getBoards() {
        return Boards;
    }

    public void setBoards(List<BoardModel> boards) {
        Boards = boards;
    }

    public Long getProject_ID() {
        return projectID;
    }

    public void setProject_ID(Long project_ID) {projectID = project_ID;
    }

    public String getProject_Name() {
        return projectName;
    }

    public void setProject_Name(String project_Name) {
        projectName = project_Name;
    }

    public String getProject_Description() {
        return projectDescription;
    }

    public void setProject_Description(String project_Description) {
        projectDescription = project_Description;
    }

    public Date getCreate_Date() {
        return createDate;
    }

    public void setCreate_Date(Date create_Date) {
        createDate = create_Date;
    }
}
