package ru.alexelistratov.hibernate.exception;

/**
 * @author alexelistratov
 * @project orm-project
 */
public class NotFoundException extends AppException {

    public NotFoundException(String message) {
        super(message, 404);
    }
}
