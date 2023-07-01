package com.csci3130.trellobackend.project.controller;

import com.csci3130.trellobackend.board.model.BoardModel;
import com.csci3130.trellobackend.project.model.ProjectModel;
import com.csci3130.trellobackend.project.service.Implementation.ProjectServiceImplementation;
import com.csci3130.trellobackend.user.model.UserModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/project")
public class ProjectController {

    private final ProjectServiceImplementation projectService;

    @Autowired

    public ProjectController(ProjectServiceImplementation projectService) {
        this.projectService = projectService;
    }

    @CrossOrigin(origins = "*")
    @PostMapping("/save")
    public String createProject(@RequestBody ProjectModel projectModel){
         return projectService.createProject(projectModel);
    }

    @DeleteMapping("/delete/{projectID}")
    public String deleteProject(@PathVariable int projectID)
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

    @GetMapping("/user/{userId}/workspaces")
    public List<ProjectModel> getUserWorkspaces(@PathVariable("userId") int userId) {
        return projectService.getUserWorkspaces(userId);
    }

    @CrossOrigin(origins = "*")
    @PutMapping("/project/{ID}")
    public ProjectModel updateWorkspace(@PathVariable int ID, @RequestBody Map<String, String> body) {
        String title = body.get("title");
        String description = body.get("description");
        return projectService.updateWorkspace(title, description, ID);
    }

    @CrossOrigin(origins = "*")
    @PatchMapping("/project/{userID}")
    public ProjectModel addUserToWorkspace(@PathVariable int userID, @RequestBody Map<String, String> body) {
        String email = body.get("email");
        return projectService.addUserToWorkspace(userID, email);
    }

    @PostMapping("addBoard/{ID}")
    public List<BoardModel> addBoardToWorkspace(@PathVariable int ID, @RequestBody Map<String, String> body) {
        String title = body.get("title");
        return projectService.addBoardToWorkspace(ID, title).getBoards();
    }

    @DeleteMapping("/{workspaceID}/{boardID}")
    public ProjectModel deleteBoardInWorkspace(@PathVariable int workspaceID, @PathVariable int boardID) {
        return projectService.deleteBoardInWorkspace(workspaceID, boardID);
    }


}
