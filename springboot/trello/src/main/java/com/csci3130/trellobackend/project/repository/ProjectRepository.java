package com.csci3130.trellobackend.project.repository;

import com.csci3130.trellobackend.project.model.ProjectModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<ProjectModel, Integer> {
    ProjectModel findByprojectid(int projectid);

    ProjectModel findByprojectName(String projectName);

    String deleteByProjectName(String projectName);
}
