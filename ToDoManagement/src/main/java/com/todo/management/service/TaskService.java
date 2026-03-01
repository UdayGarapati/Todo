package com.todo.management.service;

import com.todo.management.dto.TaskRequestDto;
import com.todo.management.dto.TaskResponseDto;
import com.todo.management.entity.TaskPriority;
import com.todo.management.entity.TaskStatus;
import org.springframework.data.domain.Page;

public interface TaskService {

    TaskResponseDto createTask(TaskRequestDto taskRequestDto);

    Page<TaskResponseDto> getAllTasks(TaskStatus status, TaskPriority priority, int page, int size, String[] sort);

    TaskResponseDto getTaskById(Long id);

    TaskResponseDto updateTask(Long id, TaskRequestDto taskRequestDto);

    void deleteTask(Long id);
}
