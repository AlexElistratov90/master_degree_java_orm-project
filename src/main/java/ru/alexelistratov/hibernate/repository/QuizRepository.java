package ru.alexelistratov.hibernate.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.alexelistratov.hibernate.entity.Quiz;

import java.util.Optional;
import java.util.UUID;

/**
 * @author alexelistratov
 * @project orm-project
 */
public interface QuizRepository extends JpaRepository<Quiz, UUID> {

    Optional<Quiz> findByModuleId(UUID moduleId);
}
