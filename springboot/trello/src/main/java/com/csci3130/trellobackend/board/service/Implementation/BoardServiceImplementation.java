package com.csci3130.trellobackend.board.service.Implementation;

import com.csci3130.trellobackend.board.model.BoardModel;
import com.csci3130.trellobackend.board.repository.BoardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BoardServiceImplementation implements com.csci3130.trellobackend.board.service.BoardService {


    @Autowired
    BoardRepository boardRepository;

    @Override
    public String createBoard(BoardModel boardModel){
        boardRepository.save(boardModel);
        return "Board data successfully created";
    }

    @Override
    public String deleteBoard(Long boardID){
        boardRepository.deleteById(boardID);
        return "Board data successfully deleted";
    }
}
