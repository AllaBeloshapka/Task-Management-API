package com.example.task_management_api.service;

import com.example.task_management_api.dto.CreateTaskRequest;
import com.example.task_management_api.dto.UpdateTaskRequest;
import com.example.task_management_api.entity.Task;
import com.example.task_management_api.entity.TaskStatus;
import com.example.task_management_api.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    public Page<Task> findAll(Pageable pageable) {
        return taskRepository.findAll(pageable);
    }

    public Task findById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Задача с ID " + id + " не найдена"));
    }

    public Task create(CreateTaskRequest request) {
        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setDueDate(request.getDueDate());
        return taskRepository.save(task);
    }

    public Task update(Long id, UpdateTaskRequest request) {
        Task task = findById(id);

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(request.getStatus());
        task.setDueDate(request.getDueDate());

        return taskRepository.save(task);
    }

    public Task updateStatus(Long id, TaskStatus status) {
        Task task = findById(id);
        task.setStatus(status);
        return taskRepository.save(task);
    }

    public void delete(Long id) {
        if (!taskRepository.existsById(id)) {
            throw new RuntimeException(
                    "Задача с ID " + id + " не найдена");
        }

        taskRepository.deleteById(id);
    }

    // Метод получает id задачи и новую дату
    public Task changeDueDate(Long id, LocalDate dueDate) {

        // Сначала находим задачу по id
        Task task = findById(id);

        // Устанавливаем новую дату выполнения задачи
        task.setDueDate(dueDate);

        // Сохраняем изменения в базе данных
        return taskRepository.save(task);
    }

    public List<Task> findByStatus(TaskStatus status) {
        return taskRepository.findByStatus(status);
    }

    public List<Task> search(String keyword) {
        return taskRepository.findByTitleContainingIgnoreCase(keyword);
    }
}
