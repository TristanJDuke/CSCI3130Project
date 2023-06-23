package com.csci3130.trellobackend.list.controller.model;

import com.csci3130.trellobackend.task.model.TaskModel;


import javax.persistence.*;
import java.util.List;

@Entity
public class ListModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "List_ID")
    private Long listID;

    @Column(name = "Title")
    private String Title;

    @Column(name = "position")
    private String position;


    @OneToMany(targetEntity = TaskModel.class, cascade = CascadeType.ALL)
    @JoinColumn(name = "assigned_list_id", referencedColumnName = "list_id")
    List<TaskModel> Task;



    public ListModel(Long list_ID, String title, String position, Long task_ID) {
        listID = list_ID;
        Title = title;
        this.position = position;
    }


    public ListModel() {
    }


    //Getter and Setter
    public List<TaskModel> getTask() {
        return Task;
    }

    public void setTask(List<TaskModel> task) {
        Task = task;
    }

    public Long getList_ID() {
        return listID;
    }

    public void setList_ID(Long list_ID) {
        listID = list_ID;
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
