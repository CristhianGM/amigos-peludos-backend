package com.cibertec.amigos_peludos.controller;

import com.cibertec.amigos_peludos.bean.dto.MascotaDto;
import com.cibertec.amigos_peludos.usecase.MascotaUseCase;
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
@RequestMapping("/mascota")
@RequiredArgsConstructor
public class MascotaController {

  private final MascotaUseCase mascotaUseCase;

  @PostMapping
  @ResponseStatus(code = HttpStatus.CREATED)
  public MascotaDto Registrar(@RequestBody MascotaDto request) {
    return mascotaUseCase.Registrar(request);
  }

  @GetMapping
  public List<MascotaDto> Listar(){
    return mascotaUseCase.Listar();
  }

  @DeleteMapping("/{id}")
  public boolean Eliminar(@PathVariable Long id) {
    return mascotaUseCase.Eliminar(id);
  }

  @PutMapping("/{id}")
  public MascotaDto Actualizar(@RequestBody MascotaDto request, @PathVariable Long id) {
    return mascotaUseCase.Actualizar(request, id);
  }

  @GetMapping("/disponibles")
  public List<MascotaDto> ListarDisponibles() {
    return mascotaUseCase.ListarDisponibles();
  }

  @GetMapping("/{id}")
  public MascotaDto BuscarPorId(@PathVariable Long id) {
    return mascotaUseCase.BuscarPorId(id);
  }
}
