package com.trello.board.service.Implementation;

import com.csci3130.trellobackend.board.model.BoardModel;
import com.csci3130.trellobackend.board.repository.BoardRepository;
import com.csci3130.trellobackend.board.service.Implementation.BoardServiceImplementation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BoardServiceImplementationTest {

    @Mock
    private BoardRepository boardRepository;

    @InjectMocks
    private BoardServiceImplementation boardService;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    public void testCreateBoard() {
        BoardModel boardModel = new BoardModel();
        String result = boardService.createBoard(boardModel);
        verify(boardRepository, times(1)).save(boardModel);
        assertEquals("Board data successfully created", result);
    }

    @Test
    public void testDeleteBoard() {
        int boardID = 1;
        String result = boardService.deleteBoard(boardID);
        verify(boardRepository, times(1)).deleteById(boardID);
        assertEquals("Board data successfully deleted", result);
    }

}