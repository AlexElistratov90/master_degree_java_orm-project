package ru.alexelistratov.hibernate.dto.response;

import lombok.Data;

import java.util.UUID;

/**
 * @author alexelistratov
 * @project orm-project
 */
@Data
public class TagShortResponse {

    private UUID id;
    private String name;
    private String slug;
}
