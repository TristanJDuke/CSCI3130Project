package com.trello.board.controller;

import com.csci3130.trellobackend.board.controller.BoardController;
import com.csci3130.trellobackend.board.model.BoardModel;
import com.csci3130.trellobackend.board.service.Implementation.BoardServiceImplementation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.test.web.servlet.MockMvc;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;


class BoardControllerTest {

    private MockMvc mockMvc;

    @Mock
    private BoardServiceImplementation boardService;

    @InjectMocks
    private BoardController boardController;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.initMocks(this);
    }


    @Test
    public void CreateBoardTest() throws Exception {
        // Prepare a board model for testing
        BoardModel boardModel = new BoardModel();
        boardModel.setBoardName("Test");

        // Mock the behavior of the boardService.createBoard() method
        when(boardService.createBoard(any(BoardModel.class))).thenReturn("Done");

        // Call the createBoard() method on the boardController
        String result = boardController.createBoard(boardModel);

        // Assert the expected result
        assertEquals("Done", result);
    }

    @Test
    public void DeleteBoardTest() throws Exception {
        // Mock the behavior of the boardService.deleteBoard() method
        when(boardService.deleteBoard(123)).thenReturn("Done");

        // Call the deleteBoard() method on the boardController
        String result = boardController.deleteBoard(123);

        // Assert the expected result
        assertEquals("Done", result);
    }
}