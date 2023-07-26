package com.trello.project.controller;

import com.csci3130.trellobackend.board.model.BoardModel;
import com.csci3130.trellobackend.project.controller.ProjectController;
import com.csci3130.trellobackend.project.model.ProjectModel;
import com.csci3130.trellobackend.project.service.Implementation.ProjectServiceImplementation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

public class ProjectControllerTest {

    public int genericId = 1;

    @Mock
    private ProjectServiceImplementation projectService;

    @InjectMocks
    private ProjectController projectController;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    public void CreateProjectTest() {
        ProjectModel projectModel = new ProjectModel();

        projectModel.setProject_ID(genericId);
        projectModel.setProjectName("Test Project");
        projectModel.setProjectDescription("Test Project");

        when(projectService.createProject(any(ProjectModel.class))).thenReturn("Project created successfully");
        String result = projectController.createProject(projectModel);

        assertEquals("Project created successfully", result);
    }

//    @Test
//    public void DeleteProjectTest() {
//        when(projectService.createProject(any(ProjectModel.class))).thenReturn("Project created successfully");
//        String result = projectController.deleteProject(genericId);
//
//        assertEquals("Project deleted successfully", result);
//    }

    @Test
    public void GetUserWorkspacesTest() {
        List<ProjectModel> projects = Collections.singletonList(new ProjectModel());
        when(projectService.getUserWorkspaces(genericId)).thenReturn(projects);
        List<ProjectModel> result = projectController.getUserWorkspaces(genericId);

        assertEquals(projects, result);
    }

    @Test
    public void UpdateWorkspaceTest() {
        Map<String, String> body = new HashMap<>();
        body.put("title", "Updated Title");
        body.put("description", "Updated Description");

        ProjectModel updatedProject = new ProjectModel();
        when(projectService.updateWorkspace("Updated Title", "Updated Description", genericId)).thenReturn(updatedProject);
        ProjectModel result = projectController.updateWorkspace(genericId, body);

        assertEquals(updatedProject, result);
    }

    @Test
    public void AddBoardToWorkspaceTest() {
        Map<String, String> body = new HashMap<>();
        body.put("title", "Board Title");
        ProjectModel projectWithBoard = new ProjectModel();
        projectWithBoard.setBoards(Collections.singletonList(new BoardModel()));
        when(projectService.addBoardToWorkspace(genericId, "Board Title")).thenReturn(projectWithBoard);
        List<BoardModel> result = projectController.addBoardToWorkspace(genericId, body);

        assertEquals(projectWithBoard.getBoards(), result);
    }


}
