package com.csci3130.trellobackend.List.entity;

import com.csci3130.trellobackend.task.model.TaskModel;


import javax.persistence.*;
import java.util.List;

@Entity
public class ListModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long List_ID;

    private String Title;

    private String position;


    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "Task_ID", referencedColumnName = "id")
    List<TaskModel> Task;


    public ListModel(Long list_ID, String title, String position, Long task_ID) {
        List_ID = list_ID;
        Title = title;
        this.position = position;
    }


    public ListModel() {
    }


    public Long getList_ID() {
        return List_ID;
    }

    public void setList_ID(Long list_ID) {
        List_ID = list_ID;
    }

    public String getTitle() {
        return Title;
    }

    public void setTitle(String title) {
        Title = title;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }
}
