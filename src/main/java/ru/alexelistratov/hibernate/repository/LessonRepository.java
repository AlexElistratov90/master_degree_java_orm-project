package ru.alexelistratov.hibernate.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.alexelistratov.hibernate.entity.Lesson;

import java.util.List;
import java.util.UUID;

/**
 * @author alexelistratov
 * @project orm-project
 */
public interface LessonRepository extends JpaRepository<Lesson, UUID> {

    List<Lesson> findByModuleId(UUID moduleId);

    List<Lesson> findByModule_Course_Id(UUID courseId);
}
