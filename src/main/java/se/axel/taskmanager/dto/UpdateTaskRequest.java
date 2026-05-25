package se.axel.taskmanager.dto;

import se.axel.taskmanager.enums.TaskStatus;

public record UpdateTaskRequest(
        TaskStatus status
) {
}
