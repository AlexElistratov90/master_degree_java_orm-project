package ru.alexelistratov.hibernate.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.alexelistratov.hibernate.entity.CourseReview;

import java.util.List;
import java.util.UUID;

/**
 * @author alexelistratov
 * @project orm-project
 */
public interface CourseReviewRepository extends JpaRepository<CourseReview, UUID> {

    List<CourseReview> findByCourseId(UUID courseId);
}
