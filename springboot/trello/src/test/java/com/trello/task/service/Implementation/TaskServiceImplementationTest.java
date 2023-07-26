package com.trello.task.service.Implementation;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.csci3130.trellobackend.task.model.TaskModel;
import com.csci3130.trellobackend.task.repository.TaskRepository;
import com.csci3130.trellobackend.task.service.Implementation.TaskServiceImplementation;
import com.csci3130.trellobackend.user.model.UserModel;
import com.csci3130.trellobackend.user.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

public class TaskServiceImplementationTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskServiceImplementation taskService;

    @Mock
    private UserRepository userRepository;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testCreateTask() {
        // Arrange
        TaskModel taskModel = new TaskModel();
        taskModel.setTask_ID(1);

        // Mock the behavior of the taskRepository.save() method
        when(taskRepository.save(any(TaskModel.class))).thenReturn(taskModel);

        // Act
        TaskModel result = taskService.createTask(taskModel);

        // Assert
        assertEquals(taskModel, result);
        assertNotNull(result.getTask_ID()); // Ensure the taskId is set
    }

//    @Test
//    public void testFindTaskByID_ValidTaskId() {
//        // Arrange
//        int taskId = 1;
//        TaskModel taskModel = new TaskModel();
//        taskModel.setTask_ID(taskId);
//
//        // Mock the behavior of the taskRepository.findById() method
//        when(taskRepository.findById(taskId)).thenReturn(Optional.of(taskModel));
//
//        // Act
//        TaskModel result = taskService.findTaskByID(taskId);
//
//        // Assert
//        assertEquals(taskModel, result);
//    }

    @Test
    public void testFindTaskByID_InvalidTaskId() {
        // Arrange
        int taskId = 1;

        // Mock the behavior of the taskRepository.findById() method to return an empty Optional
        when(taskRepository.findById(taskId)).thenReturn(Optional.empty());

        // Act and Assert
        assertNull(taskService.findTaskByID(taskId));
    }

    @Test
    public void testDeleteTask_ValidTaskId() {
        // Arrange
        int taskId = 1;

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

    @Test
    public void testChangeStatus_Success() {
        int taskId = 1;
        String newStatus = "Doing";

        TaskModel taskModel = new TaskModel();
        taskModel.setTask_ID(taskId);
        taskModel.setStatus("Pending");

        when(taskRepository.findBytaskid(taskId)).thenReturn(taskModel);

        String result = taskService.changeStatus(taskId, newStatus);

        assertEquals("Successfully change status.", result);
        assertEquals(newStatus, taskModel.getStatus());
    }

    @Test
    public void testChangeStatus_InvalidTaskId() {
        int taskId = -1; // Invalid id
        String newStatus = "Doing";

        String result = taskService.changeStatus(taskId, newStatus);

        assertEquals("Error! Null task object", result);
    }

    @Test
    public void testChangeDate_Success() {
        // Arrange
        int taskId = 1;
        Date newDate = new Date();

        TaskModel taskModel = new TaskModel();
        taskModel.setTask_ID(taskId);
        taskModel.setDue_Date(new Date()); // Assuming some initial date

        when(taskRepository.findBytaskid(taskId)).thenReturn(taskModel);

        // Act
        String result = taskService.changeDate(taskId, newDate);

        // Assert
        assertEquals("Successfully change date.", result);
        assertEquals(newDate, taskModel.getDue_Date());
        verify(taskRepository, times(1)).findBytaskid(taskId);
        verify(taskRepository, times(1)).save(taskModel);
    }

    @Test
    public void testChangeDate_InvalidTaskId() {
        // Arrange
        int taskId = -2;  //Invalid id
        Date newDate = new Date();

        TaskModel taskModel = new TaskModel();
        taskModel.setTask_ID(taskId);
        taskModel.setDue_Date(new Date()); // Assuming some initial date

        when(taskRepository.findBytaskid(taskId)).thenReturn(null);

        // Act
        String result = taskService.changeDate(taskId, newDate);

        // Assert
        assertEquals("Error! Null task object", result);
        verify(taskRepository, times(1)).findBytaskid(taskId);
        verifyNoMoreInteractions(taskRepository);
    }

    @Test
    public void testAssignMemberToTask_Success() {
        // Arrange
        int taskId = 1;
        String email = "en750279@dal.ca";

        TaskModel taskModel = new TaskModel();
        taskModel.setTask_ID(taskId);

        UserModel member = new UserModel();
        member.setUserID(123L);

        when(taskRepository.findBytaskid(taskId)).thenReturn(taskModel);
        when(userRepository.findByEmail(email)).thenReturn(member);

        // Act
        String result = taskService.assignMemberToTask(taskId, email);

        // Assert
        assertEquals("Successfully adding member to task.", result);
        assertEquals(member.getUserID(), taskModel.getAssignedMemberId());
        verify(taskRepository, times(1)).findBytaskid(taskId);
        verify(userRepository, times(1)).findByEmail(email);
        verify(taskRepository, times(1)).save(taskModel);
    }

    @Test
    public void testAssignMemberToTask_Fail() {
        // Arrange
        int taskId = 1;
        String email = "en750279@dal.ca";
        String bademail = "111@gmail.com";

        TaskModel taskModel = new TaskModel();
        taskModel.setTask_ID(taskId);

        UserModel member = new UserModel();
        member.setUserID(123L);
        member.setEmail(email);

        when(taskRepository.findBytaskid(taskId)).thenReturn(taskModel);
        when(userRepository.findByEmail(email)).thenReturn(member);

        // Act
        String result = taskService.assignMemberToTask(taskId, bademail);

        // Assert
        assertEquals("Fail to adding member. User is not exist!", result);
    }

    @Test
    public void testAssignMemberToTask_Fail2() {
        // Arrange
        int taskId = 1;
        int taskId2 = -1;
        String email = "en750279@dal.ca";

        TaskModel taskModel = new TaskModel();
        taskModel.setTask_ID(taskId);

        UserModel member = new UserModel();
        member.setUserID(123L);
        member.setEmail(email);

        when(taskRepository.findBytaskid(taskId)).thenReturn(taskModel);
        when(userRepository.findByEmail(email)).thenReturn(member);

        // Act
        String result = taskService.assignMemberToTask(taskId2, email);

        // Assert
        assertEquals("Fail to adding member. Task is not exist!", result);
    }
}

