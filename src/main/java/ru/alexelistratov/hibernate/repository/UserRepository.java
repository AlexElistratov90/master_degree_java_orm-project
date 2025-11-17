package ru.alexelistratov.hibernate.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.alexelistratov.hibernate.entity.person.User;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * @author alexelistratov
 * @project orm-project
 */
public interface UserRepository extends JpaRepository<User, UUID> {

    Optional<User> findByEmail(String email);

    List<User> findByLastName(String lastName);
}
