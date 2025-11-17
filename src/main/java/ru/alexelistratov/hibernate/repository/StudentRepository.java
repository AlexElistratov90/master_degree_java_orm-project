package ru.alexelistratov.hibernate.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.alexelistratov.hibernate.entity.person.Student;
import ru.alexelistratov.hibernate.enums.StudentStatus;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * @author alexelistratov
 * @project orm-project
 */
public interface StudentRepository extends JpaRepository<Student, UUID> {

    Optional<Student> findByStudentNo(String studentNo);

    List<Student> findByStatus(StudentStatus status);

    @EntityGraph(attributePaths = {"emails", "phones"})
    List<Student> findDistinctByStatus(StudentStatus status);
}
