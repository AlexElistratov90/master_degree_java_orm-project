package ru.alexelistratov.hibernate.dto.response;

import lombok.Data;
import ru.alexelistratov.hibernate.dto.nested.CourseInfo;
import ru.alexelistratov.hibernate.dto.nested.StudentInfo;
import ru.alexelistratov.hibernate.enums.EnrollmentRole;
import ru.alexelistratov.hibernate.enums.EnrollmentStatus;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * @author alexelistratov
 * @project orm-project
 */
@Data
public class EnrollmentResponse {

    private UUID id;
    private EnrollmentRole role;
    private LocalDateTime enrolledAt;
    private EnrollmentStatus status;
    private Double finalGrade;
    private StudentInfo student;
    private CourseInfo course;
    private LocalDateTime createdAt;
}
