package com.cibertec.amigos_peludos.mapper;

import com.cibertec.amigos_peludos.bean.dto.UserDto;
import com.cibertec.amigos_peludos.bean.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserDto toDto(User entity);
    User toEntity(UserDto dto);
}
