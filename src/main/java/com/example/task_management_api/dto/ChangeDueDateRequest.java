package com.example.task_management_api.dto;

import jakarta.validation.constraints.Future;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ChangeDueDateRequest {

    // Проверяем, чтобы дата была в будущем
    // Если пользователь передаст прошлую дату, то Spring вернёт ошибку
    @Future(message = "Дата должна быть в будущем")
    private LocalDate dueDate;

}
