package com.trello.board.model;

import com.csci3130.trellobackend.board.model.BoardModel;
import com.csci3130.trellobackend.task.model.TaskModel;
import com.csci3130.trellobackend.user.model.UserModel;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

class BoardModelTest {

    @Mock
    private TaskModel mockTask;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    void Board_IDGetSetTest() {
        int board_ID = 1;
        BoardModel boardModel = new BoardModel();
        boardModel.setBoard_ID(board_ID);

        assertEquals(board_ID, boardModel.getBoard_ID());
    }


    @Test
    void BoardNameGetSetTest() {
        String boardName = "test";
        BoardModel boardModel = new BoardModel();
        boardModel.setBoardName(boardName);

        assertEquals(boardName, boardModel.getBoardName());
    }


    @Test
    void BoardDescriptionGetSetTest() {
        String boardDescription = "test";
        BoardModel boardModel = new BoardModel();
        boardModel.setBoardDescription(boardDescription);

        assertEquals(boardDescription, boardModel.getBoardDescription());
    }

    @Test
    void TaskGetSetTest() {
        BoardModel boardModel = new BoardModel();
        List<TaskModel> tasks = new ArrayList<>();
        TaskModel mockTask1 = new TaskModel();

        mockTask1.setName("test");
        when(mockTask.getName()).thenReturn("test");
        tasks.add(mockTask1);
        boardModel.setTask(tasks);

        List<TaskModel> retrievedTasks = boardModel.getTask();
        assertEquals(tasks.size(), retrievedTasks.size());
        assertEquals(mockTask1.getName(), retrievedTasks.get(0).getName());
        assertEquals("test", retrievedTasks.get(0).getName());
    }

}