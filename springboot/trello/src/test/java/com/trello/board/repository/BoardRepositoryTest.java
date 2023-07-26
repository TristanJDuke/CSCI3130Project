package com.trello.board.repository;

import com.csci3130.trellobackend.board.model.BoardModel;
import com.csci3130.trellobackend.board.repository.BoardRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class BoardRepositoryTest {
    int boardID = 1;

    @Mock
    private BoardRepository boardRepository;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.initMocks(this);
    }


//    @Test
//    void findByBoardIDTest() {
//        BoardModel boardModel = new BoardModel();
//        boardModel.setBoard_ID(boardID);
//        BoardModel result = boardRepository.findByBoardID(boardID);
//
//        assertEquals(boardID, result.getBoard_ID());
//    }
}