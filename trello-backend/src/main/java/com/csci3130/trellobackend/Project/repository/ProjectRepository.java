package com.csci3130.trellobackend.Project.repository;

import com.csci3130.trellobackend.Membership.entiry.MembershipModel;
import com.csci3130.trellobackend.Project.entity.ProjectModel;
import com.csci3130.trellobackend.user.entiry.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Date;

public interface ProjectRepository extends JpaRepository<ProjectModel, Long> {
    ProjectModel findByprojectID(Long projectID);

    ProjectModel findByprojectName(String projectName);
}
