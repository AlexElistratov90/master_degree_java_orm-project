package ru.alexelistratov.hibernate.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * @author alexelistratov
 * @project orm-project
 */
@Data
public class AssignmentRequest {

    @NotBlank
    @Size(max = 255)
    private String title;

    @Size(max = 2000)
    private String description;

    private LocalDateTime dueDate;

    @NotNull
    private Integer maxPoints;

    @NotNull
    private UUID lessonId;
}
