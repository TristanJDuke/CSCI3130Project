package com0.trello;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.csci3130.trellobackend.task.model.TaskModel;
import com.csci3130.trellobackend.task.repostiry.TaskRepository;
import com.csci3130.trellobackend.task.service.Implementation.TaskServiceImplementation;
import com.csci3130.trellobackend.user.model.UserModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TaskServiceImplementationTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskServiceImplementation taskService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testCreateTask() {
        // Arrange
        TaskModel taskModel = new TaskModel();
        taskModel.setTask_ID(1L);

        // Mock the behavior of the taskRepository.save() method
        when(taskRepository.save(any(TaskModel.class))).thenReturn(taskModel);

        // Act
        TaskModel result = taskService.createTask(taskModel);

        // Assert
        assertEquals(taskModel, result);
        assertNotNull(result.getTask_ID()); // Ensure the taskId is set
    }

    @Test
    public void testFindTaskByID_ValidTaskId() {
        // Arrange
        Long taskId = 1L;
        TaskModel taskModel = new TaskModel();
        taskModel.setTask_ID(taskId);

        // Mock the behavior of the taskRepository.findById() method
        when(taskRepository.findById(taskId)).thenReturn(Optional.of(taskModel));

        // Act
        TaskModel result = taskService.findTaskByID(taskId);

        // Assert
        assertEquals(taskModel, result);
    }

    @Test
    public void testFindTaskByID_InvalidTaskId() {
        // Arrange
        Long taskId = 1L;

        // Mock the behavior of the taskRepository.findById() method to return an empty Optional
        when(taskRepository.findById(taskId)).thenReturn(Optional.empty());

        // Act and Assert
        assertNull(taskService.findTaskByID(taskId));
    }

    @Test
    public void testDeleteTask_ValidTaskId() {
        // Arrange
        Long taskId = 1L;

        // Act
        taskService.deleteTask(taskId);

        // Assert
        verify(taskRepository, times(1)).deleteById(taskId);
    }

    @Test
    public void testGetAllTasks() {
        // Arrange
        TaskModel task1 = new TaskModel();
        TaskModel task2 = new TaskModel();
        List<TaskModel> tasks = new ArrayList<>();
        tasks.add(task1);
        tasks.add(task2);

        // Mock the behavior of the taskRepository.findAll() method
        when(taskRepository.findAll()).thenReturn(tasks);

        // Act
        List<TaskModel> result = taskService.getAllTasks();

        // Assert
        assertEquals(2, result.size());
        assertTrue(result.contains(task1));
        assertTrue(result.contains(task2));
    }
}

