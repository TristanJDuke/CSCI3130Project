package com.trello.task.model;

import com.csci3130.trellobackend.task.model.TaskModel;
import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TaskModelTest {

    int genericID = 1;
    String name = "test name";
    String description = "test description";
    Date createDate = new Date();
    Date dueDate = new Date();

    String status = "test status";
    String reporter = "test reporter";
    String label = "test label";

    @Test
    public void GetAndSetTaskTest(){
        TaskModel taskModel = new TaskModel();

        taskModel.setTask_ID((long) genericID);
        taskModel.setName(name);
        taskModel.setDescription(description);
        taskModel.setCreate_Date(createDate);
        taskModel.setDue_Date(dueDate);
        taskModel.setStatus(status);
        taskModel.setReporter(reporter);
        taskModel.setLabel(label);

        assertEquals(genericID, taskModel.getTask_ID());
        assertEquals(name, taskModel.getName());
        assertEquals(description, taskModel.getDescription());
        assertEquals(createDate, taskModel.getCreate_Date());
        assertEquals(dueDate, taskModel.getDue_Date());
        assertEquals(status, taskModel.getStatus());
        assertEquals(reporter, taskModel.getReporter());
        assertEquals(label, taskModel.getLabel());
    }
}
