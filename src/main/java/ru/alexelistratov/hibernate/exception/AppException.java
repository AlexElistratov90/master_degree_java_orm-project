package ru.alexelistratov.hibernate.exception;

import lombok.Getter;

/**
 * @author alexelistratov
 * @project orm-project
 */
@Getter
public class AppException extends RuntimeException {

    private final int httpCode;

    public AppException(String message, int httpCode) {
        super(message);
        this.httpCode = httpCode;
    }
}
