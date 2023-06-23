package com.csci3130.trellobackend.board.model;

import com.csci3130.trellobackend.list.controller.model.ListModel;

import javax.persistence.*;
import java.util.List;

@Entity
public class BoardModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Board_ID")
    private Long boardID;

    @Column(name = "Board_Name")
    private String boardName;

    @Column(name = "Board_Description")
    private String boardDescription;




    @OneToMany(targetEntity = ListModel.class, cascade = CascadeType.ALL)
    @JoinColumn(name = "assigned_board_id", referencedColumnName = "board_id")
    List<ListModel> List;


    public BoardModel(Long board_ID, String board_Name, String board_Description) {
        boardID = board_ID;
        boardName = board_Name;
        boardDescription = board_Description;
    }

    public BoardModel() {
    }


    public Long getBoard_ID() {
        return boardID;
    }

    public void setBoard_ID(Long board_ID) {
        boardID = board_ID;
    }

    public String getBoard_Name() {
        return boardName;
    }

    public void setBoard_Name(String board_Name) {
        boardName = board_Name;
    }

    public String getBoard_Description() {
        return boardDescription;
    }

    public void setBoard_Description(String board_Description) {
        boardDescription = board_Description;
    }

    public java.util.List<ListModel> getList() {
        return List;
    }

    public void setList(java.util.List<ListModel> list) {
        List = list;
    }
}
