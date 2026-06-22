package com.cibertec.amigos_peludos.controller;

import com.cibertec.amigos_peludos.bean.dto.VeterinarioDto;
import com.cibertec.amigos_peludos.usecase.VeterinarioUseCase;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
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
@RequestMapping("/veterinario")
@RequiredArgsConstructor
public class VeterinarioController {

  private final VeterinarioUseCase veterinarioUseCase;

  @PostMapping
  @ResponseStatus(code = HttpStatus.CREATED)
  public VeterinarioDto Registrar(@RequestBody VeterinarioDto request) {
    return veterinarioUseCase.Registrar(request);
  }

  @GetMapping
  public List<VeterinarioDto> Listar(){
    return veterinarioUseCase.Listar();
  }

  @DeleteMapping("/{id}")
  public boolean Eliminar(@PathVariable Long id) {
    return veterinarioUseCase.Eliminar(id);
  }

  @PutMapping("/{id}")
  public VeterinarioDto Actualizar(@RequestBody VeterinarioDto request, @PathVariable Long id) {
    return veterinarioUseCase.Actualizar(request, id);
  }

  @GetMapping("/{id}")
  public VeterinarioDto BuscarPorId(@PathVariable Long id) {
    return veterinarioUseCase.BuscarPorId(id);
  }
}
