package com.example.task_management_api.dto;


import lombok.Data;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Data
public class CreateTaskRequest {

    @NotBlank(message = "Название обязательно")
    @Size(min = 3, max = 100, message = "Название от 3 до 100 символов")
    private String title;

    @Size(max = 500, message = "Описание максимум 500 символов")
    private String description;

    @Future(message = "Срок должен быть в будущем")
    private LocalDate dueDate;
}
