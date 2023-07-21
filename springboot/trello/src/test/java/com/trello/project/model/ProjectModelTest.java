package com.trello.project.model;

import com.csci3130.trellobackend.board.model.BoardModel;
import com.csci3130.trellobackend.project.model.ProjectModel;
import com.csci3130.trellobackend.user.model.UserModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ProjectModelTest {
    int genericID = 1;
    String projectName = "test";
    String projectDescription = "test";

    private ProjectModel projectModel;

    @BeforeEach
    public void setup() {
        projectModel = new ProjectModel();
    }

    @Test
    void Project_IDGetSetTest() {

        ProjectModel projectModel = new ProjectModel();
        projectModel.setProject_ID(genericID);

        assertEquals(genericID, projectModel.getProject_ID());
    }

    @Test
    void ProjectNameGetSetTest() {

        ProjectModel projectModel = new ProjectModel();
        projectModel.setProjectName(projectName);

        assertEquals(projectName, projectModel.getProjectName());
    }

    @Test
    void BoardDescriptionGetSetTest() {

        ProjectModel projectModel = new ProjectModel();
        projectModel.setProjectDescription(projectDescription);

        assertEquals(projectDescription, projectModel.getProjectDescription());
    }

    @Test
    void AddMemberTest(){
        UserModel user = new UserModel();
        user.setUserID((long) genericID);
        user.setFirstName("test");
        List<UserModel> list = new ArrayList<>();
        list.add(user);
        projectModel.setUsers(list);

        assertNotNull(projectModel.getUsers());
        assertEquals(1, projectModel.getUsers().size());
    }

    @Test
    void AddProjectTest(){
        BoardModel boardModel = new BoardModel();
        boardModel.setBoard_ID(genericID);
        boardModel.setBoardName("test");
        boardModel.setBoardDescription("test description");
        List<BoardModel> list = new ArrayList<>();
        list.add(boardModel);
        projectModel.setBoards(list);

        assertNotNull(projectModel.getBoards());
        assertEquals(1, projectModel.getBoards().size());

        List<BoardModel> boards = projectModel.getBoards();

        projectModel.addBoard(boardModel);
        assertEquals(boardModel, boards.get(0));
    }
}
