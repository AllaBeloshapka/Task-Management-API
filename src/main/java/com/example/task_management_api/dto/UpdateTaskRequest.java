package com.example.task_management_api.dto;

import lombok.Data;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import com.example.task_management_api.entity.TaskStatus;

@Data
public class UpdateTaskRequest {

    @NotBlank
    @Size(min = 3, max = 100)
    private String title;

    @Size(max = 500)
    private String description;

    @NotNull
    private TaskStatus status;

    @Future
    private LocalDate dueDate;
}
