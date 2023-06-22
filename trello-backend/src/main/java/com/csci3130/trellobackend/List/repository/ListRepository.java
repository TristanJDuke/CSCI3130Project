package com.csci3130.trellobackend.List.repository;

import com.csci3130.trellobackend.Board.entity.BoardModel;
import com.csci3130.trellobackend.List.entity.ListModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ListRepository extends JpaRepository<ListModel, Long> {
    BoardModel findBylistID(Long listID);
}
