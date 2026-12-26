package com.example.taskapi.service;

import com.example.taskapi.dto.TaskRequest;
import com.example.taskapi.dto.TaskResponse;
import com.example.taskapi.exception.TaskNotFoundException;
import com.example.taskapi.model.Task;
import com.example.taskapi.repository.TaskRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    @Test
    void findAllReturnsMappedResponses() {
        Task task = new Task("Learn DI", "Understand constructor injection", false);
        when(taskRepository.findAll()).thenReturn(List.of(task));

        List<TaskResponse> responses = taskService.findAll();

        assertEquals(1, responses.size());
        assertEquals("Learn DI", responses.getFirst().title());
        assertFalse(responses.getFirst().completed());
    }

    @Test
    void createSavesAndReturnsTask() {
        TaskRequest request = new TaskRequest("Write tests", "Cover service layer", false);
        when(taskRepository.save(any(Task.class))).thenAnswer(inv -> inv.getArgument(0));

        TaskResponse response = taskService.create(request);

        assertEquals("Write tests", response.title());
        assertEquals("Cover service layer", response.description());
        verify(taskRepository, times(1)).save(any(Task.class));
    }

    @Test
    void findByIdThrowsWhenMissing() {
        when(taskRepository.findById(99L)).thenReturn(Optional.empty());

        TaskNotFoundException ex = assertThrows(
                TaskNotFoundException.class,
                () -> taskService.findById(99L)
        );
        assertEquals("Task not found: 99", ex.getMessage());
    }

    @Test
    void deleteRemovesExistingTask() {
        Task task = new Task("Temp task", null, false);
        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));

        taskService.delete(1L);

        verify(taskRepository).delete(task);
    }
}
