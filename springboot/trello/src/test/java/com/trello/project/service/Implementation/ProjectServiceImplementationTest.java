package com.trello.project.service.Implementation;

import com.csci3130.trellobackend.board.model.BoardModel;
import com.csci3130.trellobackend.board.repository.BoardRepository;
import com.csci3130.trellobackend.project.model.ProjectModel;
import com.csci3130.trellobackend.project.repository.ProjectRepository;
import com.csci3130.trellobackend.project.service.Implementation.ProjectServiceImplementation;
import com.csci3130.trellobackend.user.model.UserModel;
import com.csci3130.trellobackend.user.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ProjectServiceImplementationTest {
    int genericID = 1;
    @Mock
    private ProjectRepository projectRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private BoardRepository boardRepository;

    @InjectMocks
    private ProjectServiceImplementation projectService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }


    @BeforeEach
    public void setup() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    public void CreateProjectTest() {

        ProjectModel projectModel = new ProjectModel();
        projectModel.setProject_ID(1);

        when(projectRepository.save(projectModel)).thenReturn(projectModel);
        String result = projectService.createProject(projectModel);
        assertEquals("Project data successfully created", result);

    }

    @Test
    public void testCreateProject() {
        ProjectModel projectModel = new ProjectModel();
        projectModel.setProjectName("Test Project");
        projectModel.setProjectDescription("Test Description");

        when(projectRepository.save(projectModel)).thenReturn(projectModel);
        String result = projectService.createProject(projectModel);
        assertEquals("Project data successfully created", result);
    }

//    @Test
//    public void AddBoardToWorkspaceTest() {
//        //BoardModel board = new BoardModel();
//        //board.setBoard_ID(1);
//        //ProjectModel workspace = new ProjectModel();
//        ProjectModel workspace = new ProjectModel(1 , "test", "test");
//        //List<BoardModel> boards = new ArrayList<>();
//
//        //when(projectRepository.findByProject_ID(genericID)).thenReturn(workspace);
//        //when(projectRepository.save(any(ProjectModel.class))).thenReturn(workspace);
//        ProjectModel resultWorkspace = projectService.addBoardToWorkspace(1, "test");
//
//        assertEquals(genericID, resultWorkspace.getBoards().get(0).getBoard_ID());
//    }

    @Test
    public void testDeleteBoardInWorkspace() {
        ProjectModel workspace = new ProjectModel();
        workspace.setProject_ID(genericID);

        List<BoardModel> boards = new ArrayList<>();
        BoardModel board1 = new BoardModel();
        board1.setBoard_ID(1);
        boards.add(board1);

        BoardModel board2 = new BoardModel();
        board2.setBoard_ID(genericID);
        boards.add(board2);

        workspace.setBoards(boards);

        when(projectRepository.getReferenceById(genericID)).thenReturn(workspace);
        when(boardRepository.getReferenceById(genericID)).thenReturn(board2);
        when(projectRepository.save(any(ProjectModel.class))).thenReturn(workspace);

        ProjectModel resultWorkspace = projectService.deleteBoardInWorkspace(genericID, genericID);

        assertEquals(1, resultWorkspace.getBoards().size());
        assertEquals(board1, resultWorkspace.getBoards().get(0));
    }

    @Test
    public void testDeleteProject() {
        ProjectModel projectModel = new ProjectModel();
        projectModel.setProject_ID(2);

        String result = projectService.deleteProject(2);

        assertEquals("Project data successfully deleted", result);
    }

    @Test
    public void testGetUserWorkspaces_ValidUserId() {
        // Arrange
        int userId = 1;
        UserModel user = new UserModel();
        user.setUserID((long)userId);

        ProjectModel project1 = new ProjectModel();
        project1.setProject_ID(1);

        ProjectModel project2 = new ProjectModel();
        project2.setProject_ID(2);

        List<ProjectModel> userProjects = new ArrayList<>();
        userProjects.add(project1);
        userProjects.add(project2);

        user.setProjects(userProjects);

        // Mock the behavior of the userRepository.findById() method
        when(userRepository.findById((long) userId)).thenReturn(Optional.of(user));

        // Act
        List<ProjectModel> result = projectService.getUserWorkspaces(userId);

        // Assert
        assertEquals(2, result.size());
        assertEquals(project1, result.get(0));
        assertEquals(project2, result.get(1));
    }

    @Test
    public void testGetUserWorkspaces_InvalidUserId() {
        // Arrange
        int userId = 1;

        // Mock the behavior of the userRepository.findById() method to return an empty Optional
        when(userRepository.findById((long) userId)).thenReturn(Optional.empty());

        // Act and Assert
        assertThrows(IllegalArgumentException.class, () -> {
            projectService.getUserWorkspaces(userId);
        });
    }

    @Test
    public void testAddUserToWorkspace_ValidData() {
        // Arrange
        int projectId = 1;
        String userEmail = "test@dal.ca";

        ProjectModel projectModel = new ProjectModel();
        projectModel.setProject_ID(projectId);

        UserModel user = new UserModel();
        user.setEmail(userEmail);

        when(projectRepository.getReferenceById(projectId)).thenReturn(projectModel);
        when(userRepository.findByEmail(userEmail)).thenReturn(user);
        when(projectRepository.save(any(ProjectModel.class))).thenReturn(projectModel);

        ProjectModel updatedProject = projectService.addUserToWorkspace(projectId, userEmail);

        assertTrue(updatedProject.getUsers().contains(user));
    }


    @Test
    public void testUpdateWorkspace_ValidData() {
        // Arrange
        int projectId = 1;
        String newName = "Updated Project";
        String newDescription = "Updated Description";

        ProjectModel projectModel = new ProjectModel();
        projectModel.setProject_ID(projectId);
        projectModel.setProjectName("Old Project");
        projectModel.setProjectDescription("Old Description");

        // Mock the behavior of the projectRepository.getReferenceById() and projectRepository.save() methods
        when(projectRepository.getReferenceById(projectId)).thenReturn(projectModel);
        when(projectRepository.save(any(ProjectModel.class))).thenReturn(projectModel);

        // Act
        ProjectModel updatedProject = projectService.updateWorkspace(newName, newDescription, projectId);

        // Assert
        assertEquals(newName, updatedProject.getProjectName());
        assertEquals(newDescription, updatedProject.getProjectDescription());
    }






}

