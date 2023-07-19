package com0.trello;

import com.csci3130.trellobackend.task.model.TaskModel;
import com.csci3130.trellobackend.task.repostiry.TaskRepository;
import com.csci3130.trellobackend.task.service.Implementation.TaskServiceImplementation;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class TaskTest {
    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskServiceImplementation taskServiceImplementation;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testChangeStatus_Success() {
        int taskId = 1;
        String newStatus = "Doing";

        TaskModel taskModel = new TaskModel();
        taskModel.setTask_ID(taskId);
        taskModel.setStatus("Pending");

        when(taskRepository.findBytaskid(taskId)).thenReturn(taskModel);

        String result = taskServiceImplementation.changeStatus(taskId, newStatus);

        assertEquals("Successfully change status.", result);
        assertEquals(newStatus, taskModel.getStatus());
    }

    @Test
    public void testChangeStatus_InvalidTaskId() {
        int taskId = -1; // Invalid id
        String newStatus = "Doing";

        String result = taskServiceImplementation.changeStatus(taskId, newStatus);

        assertEquals("Error! Null task object", result);
    }
}