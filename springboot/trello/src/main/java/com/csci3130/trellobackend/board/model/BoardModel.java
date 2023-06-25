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

    @Column(name = "BoardName")
    private String boardName;

    @Column(name = "BoardDescription")
    private String boardDescription;




    @OneToMany(targetEntity = ListModel.class, cascade = CascadeType.ALL)
    @JoinColumn(name = "assigned_board_id", referencedColumnName = "board_id")
    List<ListModel> List;


    public BoardModel(Long board_ID, String boardName, String boardDescription) {
        this.boardID = board_ID;
        this.boardName = boardName;
        this.boardDescription = boardDescription;
    }

    public BoardModel() {
    }


    public Long getBoard_ID() {
        return boardID;
    }

    public void setBoard_ID(Long board_ID) {
        this.boardID = board_ID;
    }

    public String getBoardName() {
        return boardName;
    }

    public void setBoardName(String boardName) {
        this.boardName = boardName;
    }

    public String getBoardDescription() {
        return boardDescription;
    }

    public void setBoardDescription(String boardDescription) {
        this.boardDescription = boardDescription;
    }

    public java.util.List<ListModel> getList() {
        return List;
    }

    public void setList(java.util.List<ListModel> list) {this.List = list;}
}
