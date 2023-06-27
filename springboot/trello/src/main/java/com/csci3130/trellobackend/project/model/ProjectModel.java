package com.csci3130.trellobackend.project.model;

import com.csci3130.trellobackend.board.model.BoardModel;
import com.csci3130.trellobackend.membership.model.MembershipModel;

import javax.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
    public class ProjectModel {


        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "project_ID")
        private Long projectID;

        @Column(name = "projectName")
        private String projectName;

        @Column(name = "projectDescription")
        private String projectDescription;

        @Column(name = "createDate")
        private Date createDate;


    @OneToMany(targetEntity = MembershipModel.class, cascade = CascadeType.ALL)
    @JoinColumn(name = "assign_project_id", referencedColumnName = "project_id")
    List<MembershipModel> Membership;

    @OneToMany(targetEntity = BoardModel.class, cascade = CascadeType.ALL)
    @JoinColumn(name = "assign_project_id", referencedColumnName = "project_id")
    List<BoardModel> Boards;



    //all args constructor
    public ProjectModel(Long project_ID, String projectName, String projectDescription, Date createDate) {
        this. projectID = project_ID;
        this. projectName = projectName;
        this. projectDescription = projectDescription;
        this. createDate = createDate;
    }

    //no arg constructor
    public ProjectModel() {
    }


    //Getter and Setter

    public List<MembershipModel> getMembership() {
        return Membership;
    }

    public void setMembership(List<MembershipModel> membership) {
        this. Membership = membership;
    }

    public List<BoardModel> getBoards() {
        return Boards;
    }

    public void setBoards(List<BoardModel> boards) {this.Boards = boards;
    }

    public Long getProject_ID() {
        return projectID;
    }

    public void setProject_ID(Long project_ID) {this. projectID = project_ID;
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

    public Date getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Date createDate) {this. createDate = createDate;
    }
}
