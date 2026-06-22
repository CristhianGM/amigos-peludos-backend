package com.cibertec.amigos_peludos.model;

import com.cibertec.amigos_peludos.bean.dto.UserCreateRequest;
import com.cibertec.amigos_peludos.bean.dto.UserDto;
import com.cibertec.amigos_peludos.bean.entity.User;
import com.cibertec.amigos_peludos.mapper.UserMapper;
import com.cibertec.amigos_peludos.persistence.UserRepository;
import com.cibertec.amigos_peludos.usecase.UserUseCase;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserModel implements UserUseCase {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper mapper;

    @Override
    public UserDto register(UserDto request) {
        log.info("UserModel::register : {}", request.getUsername());
        User entity = mapper.toEntity(request);
        entity.setPassword(passwordEncoder.encode(request.getPassword()));
        entity.setFechaRegistro(LocalDate.now());
        User saved = repository.save(entity);
        return mapper.toDto(saved);
    }

    @Override
    public UserDto findByUsername(String username) {
        User entity = repository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return mapper.toDto(entity);
    }

    @Override
    public List<UserDto> findAll() {
        return repository.findAll().stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public UserDto crearUsuario(UserCreateRequest request) {
        if (repository.findByUsername(request.getUsername()).isPresent()) {
            throw new RuntimeException("El usuario ya existe");
        }
        User.Role role;
        try {
            role = User.Role.valueOf(request.getRole());
        } catch (Exception e) {
            throw new RuntimeException("Rol invalido");
        }
        if (role == User.Role.ADMIN) {
            throw new RuntimeException("No se puede crear otro administrador desde aqui");
        }
        User entity = User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .email(request.getEmail())
                .role(role)
                .fechaRegistro(LocalDate.now())
                .build();
        return mapper.toDto(repository.save(entity));
    }
}
