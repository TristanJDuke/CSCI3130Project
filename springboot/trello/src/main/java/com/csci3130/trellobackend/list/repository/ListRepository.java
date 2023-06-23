package com.csci3130.trellobackend.list.repository;

import com.csci3130.trellobackend.board.model.BoardModel;
import com.csci3130.trellobackend.list.controller.model.ListModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ListRepository extends JpaRepository<ListModel, Long> {
    BoardModel findBylistID(Long listID);
}
