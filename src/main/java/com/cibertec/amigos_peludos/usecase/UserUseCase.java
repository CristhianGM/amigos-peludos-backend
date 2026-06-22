package com.cibertec.amigos_peludos.usecase;

import com.cibertec.amigos_peludos.bean.dto.UserCreateRequest;
import com.cibertec.amigos_peludos.bean.dto.UserDto;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public interface UserUseCase {

    UserDto register(UserDto request);
    UserDto findByUsername(String username);
    List<UserDto> findAll();
    UserDto crearUsuario(UserCreateRequest request);
}
