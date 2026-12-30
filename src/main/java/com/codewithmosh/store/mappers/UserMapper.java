package com.codewithmosh.store.mappers;

import com.codewithmosh.store.dtos.RegisterUserRequest;
import com.codewithmosh.store.dtos.UpdateUserRequest;
import com.codewithmosh.store.dtos.UserDto;
import com.codewithmosh.store.entities.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;


@Mapper(componentModel="spring")
public interface UserMapper {
    @Mapping(target="password", ignore=true)
    UserDto toDto(User user);
    @Mapping(target="id", ignore=true)
    @Mapping(target="role", ignore=true)
    @Mapping(target="addresses", ignore=true)
    @Mapping(target="profile", ignore=true)
    @Mapping(target="favoriteProducts", ignore=true)
    User toEntity(RegisterUserRequest request);
    @Mapping(target="id", ignore=true)
    @Mapping(target="role", ignore=true)
    @Mapping(target="password", ignore=true)
    @Mapping(target="addresses", ignore=true)
    @Mapping(target="profile", ignore=true)
    @Mapping(target="favoriteProducts", ignore=true)
    void update(UpdateUserRequest request, @MappingTarget User user);
}
