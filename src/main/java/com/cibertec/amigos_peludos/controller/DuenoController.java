package com.cibertec.amigos_peludos.controller;


import java.util.List;

import com.cibertec.amigos_peludos.bean.dto.DuenoDto;
import com.cibertec.amigos_peludos.usecase.DuenoUseCase;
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
@RequestMapping("/dueno")
@RequiredArgsConstructor
public class DuenoController {

  private final DuenoUseCase duenoUseCase;

  @PostMapping
  @ResponseStatus(code = HttpStatus.CREATED)
  public DuenoDto Registrar(@RequestBody DuenoDto request) {
    return duenoUseCase.Registrar(request);
  }

  @GetMapping
  public List<DuenoDto> Listar(){
    return duenoUseCase.Listar();
  }

  @DeleteMapping("/{id}")
  public boolean Eliminar(@PathVariable Long id) {
    return duenoUseCase.Eliminar(id);
  }

  @PutMapping("/{id}")
  public DuenoDto Actualizar(@RequestBody DuenoDto request, @PathVariable Long id) {
    return duenoUseCase.Actualizar(request, id);
  }

  @GetMapping("/{id}")
  public DuenoDto BuscarPorId(@PathVariable Long id) {
    return duenoUseCase.BuscarPorId(id);
  }
}
