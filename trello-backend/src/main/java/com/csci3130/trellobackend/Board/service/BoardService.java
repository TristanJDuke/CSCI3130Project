package com.csci3130.trellobackend.Board.service;

import com.csci3130.trellobackend.Board.entity.BoardModel;
import com.csci3130.trellobackend.Board.repository.BoardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BoardService implements IBoardService{


    @Autowired
    BoardRepository boardRepository;

    public String createBoard(BoardModel boardModel){
        boardRepository.save(boardModel);
        return "Board data successfully created";
    }

}
