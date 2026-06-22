package com.cibertec.amigos_peludos.model;

import com.cibertec.amigos_peludos.bean.dto.VeterinarioDto;
import com.cibertec.amigos_peludos.bean.entity.Veterinario;
import com.cibertec.amigos_peludos.mapper.VeterinarioMapper;
import com.cibertec.amigos_peludos.persistence.VeterinarioRepository;
import com.cibertec.amigos_peludos.usecase.VeterinarioUseCase;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class VeterinarioModel implements VeterinarioUseCase {

  private final VeterinarioRepository repository;
  private final VeterinarioMapper mapper;

  @Override
  public VeterinarioDto Registrar(VeterinarioDto request) {
    log.info("VeterinarioModel::Registrar : {}", request.toString());
    Veterinario entity = mapper.toEntity(request);
    entity.setFechaRegistro(LocalDate.now(ZoneId.of("America/Lima")));
    Veterinario saved = repository.save(entity);
    return mapper.toDto(saved);
  }

  @Override
  public VeterinarioDto Actualizar(VeterinarioDto request, Long id) {
    Veterinario existing = repository.findById(id)
        .orElseThrow(() -> new RuntimeException("Veterinario no existe"));
    // Update fields
    existing.setDni(request.getDni());
    existing.setNombre(request.getNombre());
    existing.setEspecialidad(request.getEspecialidad());
    existing.setClinica(request.getClinica());
    existing.setCalificacion(request.getCalificacion());
    existing.setResenas(request.getResenas());
    existing.setFoto(request.getFoto());
    //existing.setFechaRegistro(request.getFechaRegistro());
    existing.setPacientesFrecuentes(request.getPacientesFrecuentes());
    Veterinario saved = repository.save(existing);
    return mapper.toDto(saved);
  }

  @Override
  public boolean Eliminar(Long id) {
    if (!repository.existsById(id)) {
      return false;
    }
    repository.deleteById(id);
    return true;
  }

  @Override
  public List<VeterinarioDto> Listar() {
    return repository.findAll().stream()
        .map(mapper::toDto)
        .collect(Collectors.toList());
  }

  @Override
  public VeterinarioDto BuscarPorId(Long id) {
    Veterinario entity = repository.findById(id)
        .orElseThrow(() -> new RuntimeException("Veterinario no existe"));
    return mapper.toDto(entity);
  }

}
