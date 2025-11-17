package ru.alexelistratov.hibernate.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import ru.alexelistratov.hibernate.entity.person.Student;

import java.time.LocalDateTime;

/**
 * @author alexelistratov
 * @project orm-project
 */
@Getter
@Setter
@Entity
@Table(name = "quiz_submissions")
public class QuizSubmission extends AbstractEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "quiz_id", nullable = false)
    private Quiz quiz;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @Column(name = "score")
    private Double score;

    @Column(name = "taken_at", nullable = false)
    private LocalDateTime takenAt;

    @Column(name = "passed")
    private Boolean passed;
}
