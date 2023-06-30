package com.csci3130.trellobackend.project.controller;

import com.csci3130.trellobackend.project.model.ProjectModel;
import com.csci3130.trellobackend.project.service.Implementation.ProjectServiceImplementation;
import com.csci3130.trellobackend.user.model.UserModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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

    @DeleteMapping("/delete/{projectID}")
    public String deleteProject(@PathVariable Long projectID)
    {
        return projectService.deleteProject(projectID);
    }

//    @PostMapping("/workspace/users")
//    public ResponseEntity<?> addUserToWorkspace(@RequestBody UserModel user) {
//        // 在工作区中添加用户的逻辑
//        if(user == null){
//            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
//                    .body("Invalid user");
//        }
//
//        UserModel usermodel = new UserModel();
//        user.setEmail(user.getEmail());
//        user.setPassword(user.getPassword());
//
//
//
//
//        return ResponseEntity.ok("User added successfully");
//    }
}
