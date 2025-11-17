package ru.alexelistratov.hibernate.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.alexelistratov.hibernate.entity.person.Teacher;

import java.util.List;
import java.util.UUID;

/**
 * @author alexelistratov
 * @project orm-project
 */
public interface TeacherRepository extends JpaRepository<Teacher, UUID> {

    List<Teacher> findByAcademicTitle(String academicTitle);
}
