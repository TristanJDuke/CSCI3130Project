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
        private Long Project_ID;

        @Column(name = "Project_Name")
        private String Project_Name;

        @Column(name = "Project_Description")
        private String Project_Description;

        @Column(name = "Create_Date")
        private Date Create_Date;


    @OneToMany(targetEntity = MembershipModel.class, cascade = CascadeType.ALL)
    @JoinColumn(name = "assign_project_id", referencedColumnName = "project_id")
    List<MembershipModel> Membership;

    @OneToMany(targetEntity = BoardModel.class, cascade = CascadeType.ALL)
    @JoinColumn(name = "assign_project_id", referencedColumnName = "project_id")
    List<BoardModel> Boards;



    //all args constructor
    public ProjectModel(Long project_ID, String project_Name, String project_Description, Date create_Date) {
        Project_ID = project_ID;
        Project_Name = project_Name;
        Project_Description = project_Description;
        Create_Date = create_Date;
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
        return Project_ID;
    }

    public void setProject_ID(Long project_ID) {
        Project_ID = project_ID;
    }

    public String getProject_Name() {
        return Project_Name;
    }

    public void setProject_Name(String project_Name) {
        Project_Name = project_Name;
    }

    public String getProject_Description() {
        return Project_Description;
    }

    public void setProject_Description(String project_Description) {
        Project_Description = project_Description;
    }

    public Date getCreate_Date() {
        return Create_Date;
    }

    public void setCreate_Date(Date create_Date) {
        Create_Date = create_Date;
    }
}
