package ru.alexelistratov.hibernate.dto.response;

import lombok.Data;

import java.util.UUID;

/**
 * @author alexelistratov
 * @project orm-project
 */
@Data
public class AnswerOptionResponse {

    private UUID id;
    private String text;
    private boolean correct;
}
