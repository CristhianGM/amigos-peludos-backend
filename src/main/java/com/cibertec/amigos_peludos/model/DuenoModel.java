package com.cibertec.amigos_peludos.model;

import com.cibertec.amigos_peludos.bean.dto.DuenoDto;
import com.cibertec.amigos_peludos.bean.entity.Dueno;
import com.cibertec.amigos_peludos.mapper.DuenoMapper;
import com.cibertec.amigos_peludos.persistence.DuenoRepository;
import com.cibertec.amigos_peludos.persistence.MascotaRepository;
import com.cibertec.amigos_peludos.usecase.DuenoUseCase;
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
public class DuenoModel implements DuenoUseCase {

  private final DuenoRepository repository;
  private final MascotaRepository mascotaRepository;
  private final DuenoMapper mapper;

  @Override
  public DuenoDto Registrar(DuenoDto request) {
    log.info("DuenoModel::Registrar : {}", request.toString());
    Dueno entity = mapper.toEntity(request);
    entity.setFechaRegistro(LocalDate.now(ZoneId.of("America/Lima")));
    Dueno saved = repository.save(entity);
    return enriquecer(mapper.toDto(saved));
  }

  @Override
  public DuenoDto Actualizar(DuenoDto request, Long id) {
    Dueno existing = repository.findById(id)
        .orElseThrow(() -> new RuntimeException("Dueno no existe"));
    existing.setDni(request.getDni());
    existing.setNombre(request.getNombre());
    existing.setEmail(request.getEmail());
    existing.setTelefono(request.getTelefono());
    Dueno saved = repository.save(existing);
    return enriquecer(mapper.toDto(saved));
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
  public List<DuenoDto> Listar() {
    return repository.findAll().stream()
        .map(mapper::toDto)
        .map(this::enriquecer)
        .collect(Collectors.toList());
  }

  @Override
  public DuenoDto BuscarPorId(Long id) {
    Dueno entity = repository.findById(id)
        .orElseThrow(() -> new RuntimeException("Dueno no existe"));
    return enriquecer(mapper.toDto(entity));
  }

  private DuenoDto enriquecer(DuenoDto dto) {
    if (dto.getId() != null) {
      dto.setMascotasAdoptadas(
          mascotaRepository.findByDueno_Id(dto.getId()).stream()
              .map(m -> m.getNombre())
              .collect(Collectors.toList())
      );
    }
    return dto;
  }
}
