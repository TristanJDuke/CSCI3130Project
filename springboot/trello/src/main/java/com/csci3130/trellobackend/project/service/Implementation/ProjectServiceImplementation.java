package com.csci3130.trellobackend.project.service.Implementation;

import com.csci3130.trellobackend.project.model.ProjectModel;
import com.csci3130.trellobackend.project.repository.ProjectRepository;
import com.csci3130.trellobackend.project.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProjectServiceImplementation implements ProjectService {

    @Autowired
    ProjectRepository projectRepository;

    @Override
    public String createProject(ProjectModel projectModel){
        projectRepository.save(projectModel);
        return "Project data successfully created";
    }

    @Override
    public String deleteProject(Long projectID){
        projectRepository.deleteById(projectID);
        return "Project data successfully deleted";
    }
}
