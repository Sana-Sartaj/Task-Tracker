package com.sanacodes.task.mappers;

import com.sanacodes.task.domain.dto.TaskDto;
import com.sanacodes.task.domain.entites.Task;

public interface TaskMapper {

    Task fromDto(TaskDto taskDto);

    TaskDto toDto(Task task);
}
