package com.csci3130.trellobackend.board.model;

import com.csci3130.trellobackend.task.model.TaskModel;

import javax.persistence.*;
import java.util.List;

@Entity
public class BoardModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Board_ID")
    private int boardID;

    @Column(name = "boardName")
    private String boardName;

    @Column(name = "boardDescription")
    private String boardDescription;




    @OneToMany(targetEntity = TaskModel.class, cascade = CascadeType.ALL)
    @JoinColumn(name = "assigned_board_id", referencedColumnName = "board_id")
    List<TaskModel> Task;


    public BoardModel(int board_ID, String boardName, String boardDescription) {
        this.boardID = board_ID;
        this.boardName = boardName;
        this.boardDescription = boardDescription;
    }

    public BoardModel(String title) {
        this.boardName= title;
    }

    public BoardModel() {

    }


    public int getBoard_ID() {
        return boardID;
    }

    public void setBoard_ID(int board_ID) {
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

    public List<TaskModel> getTask() {
        return Task;
    }

    public void setTask(List<TaskModel> task) {
        Task = task;
    }
}
