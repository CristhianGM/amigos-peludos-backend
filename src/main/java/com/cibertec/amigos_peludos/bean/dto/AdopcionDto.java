package com.cibertec.amigos_peludos.bean.dto;

import com.cibertec.amigos_peludos.bean.entity.EstadoSeguimiento;
import java.time.LocalDate;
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
public class AdopcionDto {

  private Long id;

  private String dni;

  private String nombreCompleto;

  private String telefono;

  private String email;

  private LocalDate fechaReserva;

  private EstadoSeguimiento estadoSeguimiento;

  private String notasSeguimiento;

  private MascotaDto mascota;
}
