package com.rkt.app.dto.requestDto.task;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TaskDto {
//    @NotBlank(message = "Task title must not be blank")
//    private String taskTitle;
//    @NotBlank(message = "Task description must not be blank")
//    private String taskDescription;

    @NotNull(message = "Department Task Id is required")
    private Long departmentTaskId;

    @NotBlank(message = "Project must not be blank")
    private Long projectId;

    @NotBlank(message = "Task date must not be blank")
    private String taskDate;

    @Digits(integer = 3,fraction = 0, message = "time must be of whole number with max 3 digits")
    @Min(value = 0, message = "Minimum value of Time is 0")
    @Max(value = 900, message = "Maximum value of Time is 900 minutes")
    private int minutes;

    @NotNull(message = "Billable must not be blank")
    private boolean billable;

}
