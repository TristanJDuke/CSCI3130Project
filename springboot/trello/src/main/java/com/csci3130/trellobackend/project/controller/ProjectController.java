package com.csci3130.trellobackend.project.controller;

import com.csci3130.trellobackend.project.model.ProjectModel;
import com.csci3130.trellobackend.project.service.Implementation.ProjectServiceImplementation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/project")
public class ProjectController {

    private final ProjectServiceImplementation projectService;

    @Autowired

    public ProjectController(ProjectServiceImplementation projectService) {
        this.projectService = projectService;
    }

    @PostMapping("/save")
    public String createProject(@RequestBody ProjectModel projectModel){
         return projectService.createProject(projectModel);
    }

    //Remove
    //Update
    //Getall
}
