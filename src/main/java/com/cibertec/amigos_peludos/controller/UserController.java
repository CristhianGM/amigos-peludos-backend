package com.cibertec.amigos_peludos.controller;

import com.cibertec.amigos_peludos.bean.dto.UserCreateRequest;
import com.cibertec.amigos_peludos.bean.dto.UserDto;
import com.cibertec.amigos_peludos.usecase.UserUseCase;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class UserController {

  private final UserUseCase userUseCase;

  @GetMapping
  public List<UserDto> listar() {
    return userUseCase.findAll();
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public UserDto crear(@RequestBody UserCreateRequest request) {
    return userUseCase.crearUsuario(request);
  }
}
