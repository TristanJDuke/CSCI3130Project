package com.csci3130.trellobackend.board.controller;

import com.csci3130.trellobackend.board.model.BoardModel;
import com.csci3130.trellobackend.board.service.Implementation.BoardServiceImplementation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/board")
public class BoardController {

    private final BoardServiceImplementation boardService;

    @Autowired
    public BoardController(BoardServiceImplementation boardService) {this.boardService = boardService;}


    @PostMapping("/save")
    public String createBoard(@RequestBody BoardModel boardModel){
        return boardService.createBoard(boardModel);
    }

    @DeleteMapping("/delete/{boardID}")
    public String deleteBoard(@PathVariable Long boardID)
    {
        return boardService.deleteBoard(boardID);
    }

    //Delete
    //Update
    //GetName and description
}
