package com.cibertec.amigos_peludos.model;

import com.cibertec.amigos_peludos.bean.dto.MascotaDto;
import com.cibertec.amigos_peludos.bean.entity.Dueno;
import com.cibertec.amigos_peludos.bean.entity.Estado;
import com.cibertec.amigos_peludos.bean.entity.Mascota;
import com.cibertec.amigos_peludos.mapper.MascotaMapper;
import com.cibertec.amigos_peludos.persistence.DuenoRepository;
import com.cibertec.amigos_peludos.persistence.MascotaRepository;
import com.cibertec.amigos_peludos.usecase.MascotaUseCase;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class MascotaModel implements MascotaUseCase {

  private final MascotaRepository repository;
  private final DuenoRepository duenoRepository;
  private final MascotaMapper mapper;

  @Override
  public MascotaDto Registrar(MascotaDto request) {
    log.info("MascotaModel::Registrar : {}", request.toString());
    Mascota entity = mapper.toEntity(request);
    if (request.getDueno() != null && request.getDueno().getId() != null) {
      var dueno = findDuenoById(request.getDueno().getId());
      entity.setDueno(dueno);
    }
    Mascota saved = repository.save(entity);
    return mapper.toDto(saved);
  }

  @Override
  public MascotaDto Actualizar(MascotaDto request, Long id) {
    Mascota existing = repository.findById(id)
        .orElseThrow(() -> new RuntimeException("Mascota no existe"));
    // Update fields
    existing.setNombre(request.getNombre());
    existing.setTipo(request.getTipo());
    existing.setEdad(request.getEdad());
    existing.setSexo(request.getSexo());
    existing.setTamanio(request.getTamanio());
    existing.setDescripcion(request.getDescripcion());
    existing.setFoto(request.getFoto());
    existing.setEstado(request.getEstado());
    existing.setRaza(request.getRaza());
    existing.setEtiqueta(request.getEtiqueta());
    existing.setUbicacion(request.getUbicacion());
    // Assuming dueno is handled separately or via ID
    Mascota saved = repository.save(existing);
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
  public List<MascotaDto> Listar() {
    return repository.findAll().stream()
        .map(mapper::toDto)
        .collect(Collectors.toList());
  }

  @Override
  public List<MascotaDto> ListarDisponibles() {
    return repository.findByEstadoIn(List.of(Estado.EN_ADOPCION, Estado.URGENTE)).stream()
        .map(mapper::toDto)
        .collect(Collectors.toList());
  }

  @Override
  public MascotaDto BuscarPorId(Long id) {
    Mascota entity = repository.findById(id)
        .orElseThrow(() -> new RuntimeException("Mascota no existe"));
    return mapper.toDto(entity);
  }

  private Dueno findDuenoById(Long id) {
    return duenoRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Dueno no existe"));
  }

}
