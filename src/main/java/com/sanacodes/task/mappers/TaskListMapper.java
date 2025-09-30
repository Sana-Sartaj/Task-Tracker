package com.sanacodes.task.mappers;

import com.sanacodes.task.domain.dto.TaskListDto;
import com.sanacodes.task.domain.entites.TaskList;

public interface TaskListMapper {

    TaskList fromDto(TaskListDto taskListDto);

    TaskListDto toDto(TaskList taskList);
}
