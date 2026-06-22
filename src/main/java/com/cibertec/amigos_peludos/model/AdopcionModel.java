package com.cibertec.amigos_peludos.model;

import com.cibertec.amigos_peludos.bean.dto.AdopcionDto;
import com.cibertec.amigos_peludos.bean.entity.Adopcion;
import com.cibertec.amigos_peludos.bean.entity.Dueno;
import com.cibertec.amigos_peludos.bean.entity.Estado;
import com.cibertec.amigos_peludos.bean.entity.EstadoSeguimiento;
import com.cibertec.amigos_peludos.bean.entity.Mascota;
import com.cibertec.amigos_peludos.config.TransicionesAdopcion;
import com.cibertec.amigos_peludos.mapper.AdopcionMapper;
import com.cibertec.amigos_peludos.persistence.AdopcionRepository;
import com.cibertec.amigos_peludos.persistence.DuenoRepository;
import com.cibertec.amigos_peludos.persistence.MascotaRepository;
import com.cibertec.amigos_peludos.usecase.AdopcionUseCase;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.EnumSet;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class AdopcionModel implements AdopcionUseCase {

  private static final EnumSet<EstadoSeguimiento> ESTADOS_DUENO = TransicionesAdopcion.ESTADOS_DUENO;

  private final AdopcionRepository repository;
  private final MascotaRepository mascotaRepository;
  private final DuenoRepository duenoRepository;
  private final AdopcionMapper mapper;

  @Override
  @Transactional
  public AdopcionDto Registrar(AdopcionDto request) {
    log.info("AdopcionModel::Registrar : {}", request);
    if (request.getMascota() == null || request.getMascota().getId() == null) {
      throw new RuntimeException("Debe seleccionar una mascota");
    }
    Mascota mascota = mascotaRepository.findById(request.getMascota().getId())
        .orElseThrow(() -> new RuntimeException("Mascota no existe"));

    validarMascotaDisponible(mascota);

    Adopcion entity = Adopcion.builder()
        .dni(request.getDni())
        .nombreCompleto(request.getNombreCompleto())
        .telefono(request.getTelefono())
        .email(request.getEmail())
        .fechaReserva(LocalDate.now(ZoneId.of("America/Lima")))
        .estadoSeguimiento(EstadoSeguimiento.PENDIENTE)
        .notasSeguimiento(request.getNotasSeguimiento())
        .mascota(mascota)
        .build();

    Adopcion saved = repository.save(entity);
    return mapper.toDto(saved);
  }

  @Override
  @Transactional
  public AdopcionDto Actualizar(AdopcionDto request, Long id) {
    Adopcion existing = repository.findById(id)
        .orElseThrow(() -> new RuntimeException("Adopcion no existe"));

    existing.setDni(request.getDni());
    existing.setNombreCompleto(request.getNombreCompleto());
    existing.setTelefono(request.getTelefono());
    existing.setEmail(request.getEmail());
    if (request.getFechaReserva() != null) {
      existing.setFechaReserva(request.getFechaReserva());
    }
    if (request.getNotasSeguimiento() != null) {
      existing.setNotasSeguimiento(request.getNotasSeguimiento());
    }

    if (request.getEstadoSeguimiento() != null) {
      EstadoSeguimiento estadoAnterior = existing.getEstadoSeguimiento();
      EstadoSeguimiento nuevoEstado = request.getEstadoSeguimiento();

      if (nuevoEstado != estadoAnterior) {
        TransicionesAdopcion.validar(estadoAnterior, nuevoEstado);
        existing.setEstadoSeguimiento(nuevoEstado);

        if (nuevoEstado == EstadoSeguimiento.RECHAZADA && ESTADOS_DUENO.contains(estadoAnterior)) {
          liberarMascota(existing);
        } else if (ESTADOS_DUENO.contains(nuevoEstado)) {
          registrarComoDueno(existing);
        } else if (nuevoEstado == EstadoSeguimiento.RECHAZADA) {
          log.info("Adopcion {} rechazada. La mascota sigue disponible.", id);
        }
      }
    }

    Adopcion saved = repository.save(existing);
    return mapper.toDto(saved);
  }

  @Transactional
  public void sincronizarAdopcionesAprobadas() {
    repository.findAll().stream()
        .filter(a -> a.getEstadoSeguimiento() != null && ESTADOS_DUENO.contains(a.getEstadoSeguimiento()))
        .forEach(this::registrarComoDueno);
  }

  private void validarMascotaDisponible(Mascota mascota) {
    if (mascota.getEstado() == Estado.ADOPTADO) {
      throw new RuntimeException("La mascota ya fue adoptada");
    }
  }

  private void registrarComoDueno(Adopcion adopcion) {
    Mascota mascota = mascotaRepository.findById(adopcion.getMascota().getId())
        .orElseThrow(() -> new RuntimeException("Mascota no existe"));

    if (mascota.getDueno() != null
        && !mascota.getDueno().getDni().equals(adopcion.getDni())) {
      throw new RuntimeException("La mascota ya tiene otro dueño registrado");
    }

    Dueno dueno = duenoRepository.findByDni(adopcion.getDni())
        .orElseGet(() -> duenoRepository.save(Dueno.builder()
            .dni(adopcion.getDni())
            .nombre(adopcion.getNombreCompleto())
            .email(adopcion.getEmail())
            .telefono(adopcion.getTelefono())
            .fechaRegistro(LocalDate.now(ZoneId.of("America/Lima")))
            .build()));

    dueno.setNombre(adopcion.getNombreCompleto());
    dueno.setEmail(adopcion.getEmail());
    dueno.setTelefono(adopcion.getTelefono());
    duenoRepository.save(dueno);

    mascota.setDueno(dueno);
    mascota.setEstado(Estado.ADOPTADO);
    mascotaRepository.save(mascota);

    log.info("Dueño {} vinculado a mascota {}", dueno.getNombre(), mascota.getNombre());
  }

  private void liberarMascota(Adopcion adopcion) {
    Mascota mascota = mascotaRepository.findById(adopcion.getMascota().getId())
        .orElseThrow(() -> new RuntimeException("Mascota no existe"));
    mascota.setDueno(null);
    mascota.setEstado(Estado.EN_ADOPCION);
    mascotaRepository.save(mascota);
    log.info("Mascota {} liberada tras rechazo de adopcion {}", mascota.getNombre(), adopcion.getId());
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
  public List<AdopcionDto> Listar() {
    return repository.findAll().stream()
        .map(mapper::toDto)
        .collect(Collectors.toList());
  }

  @Override
  public List<AdopcionDto> ListarPorEmail(String email) {
    return repository.findByEmailOrderByFechaReservaDesc(email).stream()
        .map(mapper::toDto)
        .collect(Collectors.toList());
  }

  @Override
  public AdopcionDto BuscarPorId(Long id) {
    Adopcion entity = repository.findById(id)
        .orElseThrow(() -> new RuntimeException("Adopcion no existe"));
    return mapper.toDto(entity);
  }
}
