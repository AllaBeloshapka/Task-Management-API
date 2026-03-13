package com.example.task_management_api.dto;

import lombok.Data;
import jakarta.validation.constraints.NotNull;
import com.example.task_management_api.entity.TaskStatus;

@Data
public class UpdateStatusRequest {

    @NotNull(message = "Статус обязателен")
    private TaskStatus status;
}
