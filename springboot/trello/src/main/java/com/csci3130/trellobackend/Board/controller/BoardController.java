package com.csci3130.trellobackend.Board.controller;

import com.csci3130.trellobackend.Board.entity.BoardModel;
import com.csci3130.trellobackend.Board.service.BoardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/board")
public class BoardController {

    @Autowired
    BoardService boardService;


    @PostMapping("/save")
    public String createBoard(@RequestBody BoardModel boardModel){
        String response = boardService.createBoard(boardModel);
        return response;
    }

    //Delete
    //Update
    //GetName and discription
}
