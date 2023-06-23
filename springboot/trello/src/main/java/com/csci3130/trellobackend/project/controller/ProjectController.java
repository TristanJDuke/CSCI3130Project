package com.csci3130.trellobackend.project.controller;

import com.csci3130.trellobackend.project.model.ProjectModel;
import com.csci3130.trellobackend.project.service.Implementation.ProjectServiceImplementation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
@RequestMapping("/project")
public class ProjectController {


    @Autowired
    ProjectServiceImplementation projectService;


    @PostMapping("/save")
    public String createProject(@RequestBody ProjectModel projectModel){
        String response = projectService.createProject(projectModel);
        return response;
    }

    //Remove
    //Update
    //Getall
}
