package com.cibertec.amigos_peludos.controller;

import com.cibertec.amigos_peludos.bean.dto.AdopcionDto;
import com.cibertec.amigos_peludos.security.CustomUserDetails;
import com.cibertec.amigos_peludos.usecase.AdopcionUseCase;
import java.io.Serializable;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/adopcion")
@RequiredArgsConstructor
public class AdopcionController implements Serializable {

  private static final long serialVersionUID = 1L;

  private final AdopcionUseCase adopcionUseCase;

  @PostMapping
  @ResponseStatus(code = HttpStatus.CREATED)
  public AdopcionDto Registrar(@RequestBody AdopcionDto request) {
    return adopcionUseCase.Registrar(request);
  }

  @GetMapping
  public List<AdopcionDto> Listar(){
    return adopcionUseCase.Listar();
  }

  @GetMapping("/mis-solicitudes")
  @PreAuthorize("hasRole('ADOPTANTE')")
  public List<AdopcionDto> misSolicitudes(Authentication authentication) {
    CustomUserDetails user = (CustomUserDetails) authentication.getPrincipal();
    return adopcionUseCase.ListarPorEmail(user.getUser().getEmail());
  }

  @DeleteMapping("/{id}")
  public boolean Eliminar(@PathVariable Long id) {
    return adopcionUseCase.Eliminar(id);
  }

  @PutMapping("/{id}")
  public AdopcionDto Actualizar(@RequestBody AdopcionDto request, @PathVariable Long id) {
    return adopcionUseCase.Actualizar(request, id);
  }

  @GetMapping("/{id}")
  public AdopcionDto BuscarPorId(@PathVariable Long id) {
    return adopcionUseCase.BuscarPorId(id);
  }
}
