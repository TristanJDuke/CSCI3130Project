package com.csci3130.trellobackend.Board.entity;

import com.csci3130.trellobackend.List.entity.ListModel;

import javax.persistence.*;
import java.util.List;

@Entity
public class BoardModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Board_ID;

    private String Board_Description;




    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "List_ID", referencedColumnName = "id")
    List<ListModel> List;






    public BoardModel(Long board_ID, String board_Description, Long list_ID) {
        Board_ID = board_ID;
        Board_Description = board_Description;
    }


    public BoardModel() {
    }


    public Long getBoard_ID() {
        return Board_ID;
    }

    public void setBoard_ID(Long board_ID) {
        Board_ID = board_ID;
    }

    public String getBoard_Description() {
        return Board_Description;
    }

    public void setBoard_Description(String board_Description) {
        Board_Description = board_Description;
    }
}
