package ru.alexelistratov.hibernate.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.alexelistratov.hibernate.entity.Tag;

import java.util.Optional;
import java.util.UUID;

/**
 * @author alexelistratov
 * @project orm-project
 */
public interface TagRepository extends JpaRepository<Tag, UUID> {

    Optional<Tag> findBySlug(String slug);
}
