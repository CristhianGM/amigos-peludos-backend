package com.cibertec.amigos_peludos.bean.dto;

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
public class VeterinarioDto {

  private Long id;

  private String dni;

  private String nombre;

  private String especialidad;

  private String clinica;

  private Double calificacion;

  private Integer resenas;

  private String foto;

  private LocalDate fechaRegistro;

  private String pacientesFrecuentes;
}
