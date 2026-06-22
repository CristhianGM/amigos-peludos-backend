package com.cibertec.amigos_peludos.controller;

import com.cibertec.amigos_peludos.bean.dto.AuthRequest;
import com.cibertec.amigos_peludos.bean.dto.AuthResponse;
import com.cibertec.amigos_peludos.bean.dto.RegisterRequest;
import com.cibertec.amigos_peludos.bean.dto.UserDto;
import com.cibertec.amigos_peludos.bean.entity.User;
import com.cibertec.amigos_peludos.security.AuthService;
import com.cibertec.amigos_peludos.usecase.UserUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final UserUseCase userUseCase;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<UserDto> register(@RequestBody RegisterRequest request) {
        User user = User.builder()
                .username(request.getUsername())
                .password(request.getPassword())
                .email(request.getEmail())
                .role(User.Role.ADOPTANTE)
                .build();
        UserDto savedUser = userUseCase.register(new UserDto(user.getId(), user.getUsername(), user.getPassword(),
            user.getEmail(), user.getRole().name(), user.getFechaRegistro()));
        return ResponseEntity.ok(savedUser);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        AuthResponse response = authService.login(request);
        return ResponseEntity.ok(response);
    }
}
