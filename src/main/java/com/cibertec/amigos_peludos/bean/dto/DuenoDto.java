package com.cibertec.amigos_peludos.bean.dto;

import java.time.LocalDate;
import java.util.List;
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
public class DuenoDto {

  private Long id;

  private String dni;
  private String nombre;

  private String email;

  private String telefono;

  private LocalDate fechaRegistro;

  private List<String> mascotasAdoptadas;
}
