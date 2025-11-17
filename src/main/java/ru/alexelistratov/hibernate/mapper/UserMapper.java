package ru.alexelistratov.hibernate.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.Mapping;
import ru.alexelistratov.hibernate.dto.response.UserResponse;
import ru.alexelistratov.hibernate.entity.person.User;

import java.util.List;

/**
 * @author alexelistratov
 * @project orm-project
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserMapper {

    @Mapping(target = "role", expression = "java(user.getRole() != null ? user.getRole().name() : null)")
    UserResponse toResponse(User user);

    List<UserResponse> toResponseList(List<User> users);
}
