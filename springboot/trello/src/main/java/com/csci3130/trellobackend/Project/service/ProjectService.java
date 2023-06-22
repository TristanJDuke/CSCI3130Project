package com.csci3130.trellobackend.Project.service;

import com.csci3130.trellobackend.Project.entity.ProjectModel;
import com.csci3130.trellobackend.Project.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProjectService implements IProjectService{

    @Autowired
    ProjectRepository projectRepository;

    public String createProject(ProjectModel projectModel){
        projectRepository.save(projectModel);
        return "Project data successfully created";
    }


}
