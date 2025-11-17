package ru.alexelistratov.hibernate.entity.person;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import ru.alexelistratov.hibernate.entity.AbstractEntity;
import ru.alexelistratov.hibernate.enums.UserRole;

import java.time.LocalDate;

/**
 * @author alexelistratov
 * @project orm-project
 */
@Getter
@Setter
@Entity
@Table(name = "users")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class User extends AbstractEntity {

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(name = "external_ref", length = 100)
    private String externalRef;

    @Column(name = "birth_date")
    private LocalDate birthDate;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false, length = 30)
    private UserRole role;

    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private UserProfile profile;
}
