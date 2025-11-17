package ru.alexelistratov.hibernate.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.alexelistratov.hibernate.entity.AnswerOption;

import java.util.List;
import java.util.UUID;

/**
 * @author alexelistratov
 * @project orm-project
 */
public interface AnswerOptionRepository extends JpaRepository<AnswerOption, UUID> {

    List<AnswerOption> findByQuestionId(UUID questionId);
}
