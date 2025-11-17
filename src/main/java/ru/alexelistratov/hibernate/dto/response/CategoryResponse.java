package ru.alexelistratov.hibernate.dto.response;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * @author alexelistratov
 * @project orm-project
 */
@Data
public class CategoryResponse {

    private UUID id;
    private String name;
    private String slug;
    private LocalDateTime createdAt;
}
