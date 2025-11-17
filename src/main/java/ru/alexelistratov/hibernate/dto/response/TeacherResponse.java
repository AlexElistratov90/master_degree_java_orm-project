package ru.alexelistratov.hibernate.dto.response;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * @author alexelistratov
 * @project orm-project
 */
@Data
public class TeacherResponse {

    private UUID id;
    private String firstName;
    private String lastName;
    private String externalRef;
    private LocalDate birthDate;
    private String email;
    private String academicTitle;
    private LocalDateTime createdAt;
}
