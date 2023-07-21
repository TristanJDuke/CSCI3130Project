package com.trello.task.repository;
import com.csci3130.trellobackend.task.model.TaskModel;
import com.csci3130.trellobackend.task.repository.TaskRepository;
import com.csci3130.trellobackend.task.service.Implementation.TaskServiceImplementation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;



import java.util.Date;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

public class TaskRespositoryTest {

    int genericID = 1;
    String name = "test name";
    String description = "test description";
    Date createDate = new Date();
    Date dueDate = new Date();

    String status = "test status";
    String reporter = "test reporter";
    String label = "test label";


    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskServiceImplementation taskService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testFindByTaskID() {

        TaskModel taskModel = new TaskModel();
        taskModel.setName(name);
        taskModel.setDescription(description);
        taskModel.setCreate_Date(createDate);
        taskModel.setDue_Date(dueDate);
        taskModel.setStatus(status);
        taskModel.setReporter(reporter);
        taskModel.setLabel(label);

        when(taskRepository.findBytaskID((long) genericID)).thenReturn(taskModel);

        TaskModel foundTask = taskService.findTaskByID((long) genericID);
        assertEquals(foundTask,taskModel);
    }

    @Test
    public void testFindByStatus() {
        TaskModel taskModel = new TaskModel();
        taskModel.setName(name);
        taskModel.setDescription(description);
        taskModel.setCreate_Date(createDate);
        taskModel.setDue_Date(dueDate);
        taskModel.setStatus(status);
        taskModel.setReporter(reporter);
        taskModel.setLabel(label);

        TaskModel foundTask = taskRepository.findBystatus(status);
        assertEquals(foundTask,taskModel);

    }

    @Test
    public void testFindByLabel() {
        TaskModel taskModel = new TaskModel();
        taskModel.setName(name);
        taskModel.setDescription(description);
        taskModel.setCreate_Date(createDate);
        taskModel.setDue_Date(dueDate);
        taskModel.setStatus(status);
        taskModel.setReporter(reporter);
        taskModel.setLabel(label);

        TaskModel foundTask = taskRepository.findBylabel(label);
        assertEquals(foundTask,taskModel);
    }
}
