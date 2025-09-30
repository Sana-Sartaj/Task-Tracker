package com.sanacodes.task.domain.dto;


import com.sanacodes.task.domain.entites.TaskPriority;
import com.sanacodes.task.domain.entites.TaskStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public record TaskDto(

    UUID id,
    String title,
    String description,
    LocalDateTime dueDate,
    TaskPriority priority,
    TaskStatus status
 ) {
}
