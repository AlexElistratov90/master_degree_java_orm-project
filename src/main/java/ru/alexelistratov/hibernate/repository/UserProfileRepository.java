package ru.alexelistratov.hibernate.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.alexelistratov.hibernate.entity.person.UserProfile;

import java.util.UUID;

/**
 * @author alexelistratov
 * @project orm-project
 */
public interface UserProfileRepository extends JpaRepository<UserProfile, UUID> {
}
