package com.csci3130.trellobackend.Board.entity;

import com.csci3130.trellobackend.List.entity.ListModel;

import javax.persistence.*;
import java.util.List;

@Entity
public class BoardModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Board_ID;

    private String Board_Name;
    private String Board_Description;




    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "List_ID", referencedColumnName = "id")
    List<ListModel> List;


    public BoardModel(Long board_ID, String board_Name, String board_Description, java.util.List<ListModel> list) {
        Board_ID = board_ID;
        Board_Name = board_Name;
        Board_Description = board_Description;
        List = list;
    }

    public BoardModel() {
    }


    public Long getBoard_ID() {
        return Board_ID;
    }

    public void setBoard_ID(Long board_ID) {
        Board_ID = board_ID;
    }

    public String getBoard_Name() {
        return Board_Name;
    }

    public void setBoard_Name(String board_Name) {
        Board_Name = board_Name;
    }

    public String getBoard_Description() {
        return Board_Description;
    }

    public void setBoard_Description(String board_Description) {
        Board_Description = board_Description;
    }

    public java.util.List<ListModel> getList() {
        return List;
    }

    public void setList(java.util.List<ListModel> list) {
        List = list;
    }
}
