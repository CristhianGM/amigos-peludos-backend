package com.cibertec.amigos_peludos.bean.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReporteResumenDto {

  private long totalMascotas;
  private long mascotasEnAdopcion;
  private long mascotasAdoptadas;
  private long totalAdopciones;
  private long adopcionesPendientes;
  private long adopcionesEnSeguimiento;
  private long totalDuenos;
  private long totalVeterinarios;
}
