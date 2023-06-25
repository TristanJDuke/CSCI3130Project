package com.csci3130.trellobackend.board.service;

import com.csci3130.trellobackend.board.model.BoardModel;

public interface BoardService {

    String createBoard(BoardModel boardModel);

    String deleteBoard(Long boardID);
}
