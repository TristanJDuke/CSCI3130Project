package com.csci3130.trellobackend.board.controller;

import com.csci3130.trellobackend.board.model.BoardModel;
import com.csci3130.trellobackend.board.service.Implementation.BoardServiceImplementation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/board")
public class BoardController {

    @Autowired
    BoardServiceImplementation boardService;


    @PostMapping("/save")
    public String createBoard(@RequestBody BoardModel boardModel){
        return boardService.createBoard(boardModel);
    }

    //Delete
    //Update
    //GetName and description
}
