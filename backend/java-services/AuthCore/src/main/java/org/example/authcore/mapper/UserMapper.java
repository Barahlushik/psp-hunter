package org.example.authcore.mapper;

import org.example.authcore.dto.AuthResponse;
import org.example.authcore.dto.RegisterRequest;
import org.example.authcore.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "password", ignore = true)
    User registerToUser(RegisterRequest request);

    AuthResponse userToAuthResponse(User user, String token);
}
