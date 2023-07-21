package com0.trello;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.csci3130.trellobackend.board.model.BoardModel;
import com.csci3130.trellobackend.board.repository.BoardRepository;
import com.csci3130.trellobackend.project.model.ProjectModel;
import com.csci3130.trellobackend.project.repository.ProjectRepository;
import com.csci3130.trellobackend.project.service.Implementation.ProjectServiceImplementation;
import com.csci3130.trellobackend.project.service.ProjectService;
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

public class ProjectServiceImplementationTest {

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

    @Test
    public void testCreateProject() {
        // Arrange
        ProjectModel projectModel = new ProjectModel();
        projectModel.setProjectName("Test Project");
        projectModel.setProjectDescription("Test Description");

        // Mock the behavior of the projectRepository.save() method
        when(projectRepository.save(any(ProjectModel.class))).thenReturn(projectModel);

        // Act
        String result = projectService.createProject(projectModel);

        // Assert
        assertEquals("Project data successfully created", result);
        assertEquals(1, projectModel.getProject_ID()); // Ensure the ID is set correctly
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

    @Test
    public void testAddUserToWorkspace_ValidData() {
        // Arrange
        int projectId = 1;
        String userEmail = "test@example.com";

        ProjectModel projectModel = new ProjectModel();
        projectModel.setProject_ID(projectId);

        UserModel user = new UserModel();
        user.setEmail(userEmail);

        when(projectRepository.getReferenceById(projectId)).thenReturn(projectModel);
        when(userRepository.findByEmail(userEmail)).thenReturn(user);
        when(projectRepository.save(any(ProjectModel.class))).thenReturn(projectModel);

        // Act
        ProjectModel updatedProject = projectService.addUserToWorkspace(projectId, userEmail);

        // Assert
        assertTrue(updatedProject.getUsers().contains(user));
    }

    @Test
    public void testAddBoardToWorkspace_ValidData() {
        // Arrange
        int projectId = 1;
        String boardTitle = "New Board";

        ProjectModel projectModel = new ProjectModel();
        projectModel.setProject_ID(projectId);

        when(projectRepository.getReferenceById(projectId)).thenReturn(projectModel);
        when(boardRepository.saveAndFlush(any(BoardModel.class))).thenReturn(new BoardModel());

        // Act
        ProjectModel updatedProject = projectService.addBoardToWorkspace(projectId, boardTitle);

        // Assert
        assertEquals(1, updatedProject.getBoards().size());
        assertEquals(boardTitle, updatedProject.getBoards().get(0).getBoardName());
    }


}
