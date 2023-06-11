package com.csci3130.trellobackend.Board.repository;

import com.csci3130.trellobackend.Board.entity.BoardModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BoardRepository extends JpaRepository<BoardModel, Long> {

    BoardModel findByBoard_ID(String Board_ID);
}
