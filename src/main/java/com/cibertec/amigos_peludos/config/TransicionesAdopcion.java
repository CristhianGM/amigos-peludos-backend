package com.cibertec.amigos_peludos.config;

import com.cibertec.amigos_peludos.bean.entity.EstadoSeguimiento;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;

public final class TransicionesAdopcion {

  private TransicionesAdopcion() {}

  public static final EnumSet<EstadoSeguimiento> ESTADOS_DUENO = EnumSet.of(
      EstadoSeguimiento.APROBADA,
      EstadoSeguimiento.EN_SEGUIMIENTO,
      EstadoSeguimiento.COMPLETADA
  );

  private static final Map<EstadoSeguimiento, Set<EstadoSeguimiento>> PERMITIDAS = Map.of(
      EstadoSeguimiento.PENDIENTE, Set.of(
          EstadoSeguimiento.EN_REVISION, EstadoSeguimiento.APROBADA, EstadoSeguimiento.RECHAZADA),
      EstadoSeguimiento.EN_REVISION, Set.of(
          EstadoSeguimiento.APROBADA, EstadoSeguimiento.RECHAZADA, EstadoSeguimiento.PENDIENTE),
      EstadoSeguimiento.APROBADA, Set.of(
          EstadoSeguimiento.EN_SEGUIMIENTO, EstadoSeguimiento.COMPLETADA, EstadoSeguimiento.RECHAZADA),
      EstadoSeguimiento.EN_SEGUIMIENTO, Set.of(
          EstadoSeguimiento.COMPLETADA, EstadoSeguimiento.RECHAZADA),
      EstadoSeguimiento.COMPLETADA, Set.of(),
      EstadoSeguimiento.RECHAZADA, Set.of(EstadoSeguimiento.PENDIENTE)
  );

  public static void validar(EstadoSeguimiento actual, EstadoSeguimiento nuevo) {
    if (actual == null || actual == nuevo) {
      return;
    }
    Set<EstadoSeguimiento> destinos = PERMITIDAS.get(actual);
    if (destinos == null || !destinos.contains(nuevo)) {
      throw new RuntimeException(
          "Transicion no permitida de " + actual + " a " + nuevo);
    }
  }
}
