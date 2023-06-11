package com.csci3130.trellobackend.Project.repository;

import com.csci3130.trellobackend.Membership.entiry.MembershipModel;
import com.csci3130.trellobackend.Project.entity.ProjectModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Date;

public interface ProjectRepository extends JpaRepository<ProjectModel, Long> {

    MembershipModel findByProject_ID(Long Project_ID);

    MembershipModel findByCreate_Date(Date Create_Date);
}
