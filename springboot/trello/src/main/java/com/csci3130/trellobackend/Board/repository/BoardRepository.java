package com.csci3130.trellobackend.Board.repository;

import com.csci3130.trellobackend.Board.entity.BoardModel;
import com.csci3130.trellobackend.Project.entity.ProjectModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BoardRepository extends JpaRepository<BoardModel, Long> {
    BoardModel findByboardID(Long boardID);
}
