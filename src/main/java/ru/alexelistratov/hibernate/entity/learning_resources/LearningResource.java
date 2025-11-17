package ru.alexelistratov.hibernate.entity.learning_resources;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import ru.alexelistratov.hibernate.entity.AbstractEntity;
import ru.alexelistratov.hibernate.enums.Complexity;

/**
 * @author alexelistratov
 * @project orm-project
 */
@Getter
@Setter
@Entity
@Table(name = "learning_resources")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "resource_type", discriminatorType = DiscriminatorType.STRING)
public abstract class LearningResource extends AbstractEntity {

    @Column(name = "title", nullable = false)
    private String title;

    @Enumerated(EnumType.STRING)
    @Column(name = "complexity")
    private Complexity complexity;
}
