package com.example.task_management_api.dto;
//Фильтр - показывает задачи с определённым статусом
//или задачи где в тексте есть определённое слово

import com.example.task_management_api.entity.TaskStatus;
import lombok.Data;

@Data
public class TaskFilterRequest {

    //Поиск по статусу (используем enum)
    private TaskStatus status;

    //Поиск по слову
    private String keyword;

}
