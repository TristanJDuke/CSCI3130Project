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

import static org.junit.jupiter.api.Assertions.assertEquals;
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
    public void setup() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    public void CreateProjectTest() {

        ProjectModel projectModel = new ProjectModel();
        projectModel.setProject_ID(genericID);

        when(projectRepository.save(projectModel)).thenReturn(projectModel);
        String result = projectService.createProject(projectModel);
        assertEquals("Project data successfully created", result);

    }

    @Test
    public void DeleteProjectTest() {

        String result = projectService.deleteProject(genericID);
        assertEquals("Project data successfully created", result);

    }

    @Test
    public void GetUserWorkspacesTest() {
        UserModel user = new UserModel();
        user.setUserID((long) genericID);
        List<ProjectModel> projects = new ArrayList<>();
        ProjectModel project = new ProjectModel();
        project.setProject_ID(genericID);
        projects.add(project);
        user.setProjects(projects);

        doReturn(java.util.Optional.of(user)).when(userRepository).findById((long) genericID);

        List<ProjectModel> result = projectService.getUserWorkspaces(genericID);

        assertEquals(projects, result);
    }

    @Test
    public void AddUserToWorkspaceTest() {
        UserModel user = new UserModel();
        user.setUserID((long) genericID);
        ProjectModel workspace = new ProjectModel();
        String email = "test";
        workspace.setProject_ID(genericID);

        when(projectRepository.getReferenceById(genericID)).thenReturn(workspace);
        when(userRepository.findByEmail(email)).thenReturn(user);
        when(projectRepository.save(any(ProjectModel.class))).thenReturn(workspace);

        ProjectModel resultWorkspace = projectService.addUserToWorkspace(genericID, email);

        assertEquals(1, resultWorkspace.getUsers().size());
    }

    @Test
    public void AddBoardToWorkspaceTest() {
        BoardModel board = new BoardModel();
        board.setBoard_ID(genericID);
        ProjectModel workspace = new ProjectModel();
        workspace.setProject_ID(genericID);
        List<BoardModel> boards = new ArrayList<>();
        workspace.setBoards(boards);

        when(projectRepository.getReferenceById(genericID)).thenReturn(workspace);
        when(projectRepository.save(any(ProjectModel.class))).thenReturn(workspace);
        ProjectModel resultWorkspace = projectService.addBoardToWorkspace(genericID, "test");

        assertEquals(genericID, resultWorkspace.getBoards().get(0).getBoard_ID());
    }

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
}