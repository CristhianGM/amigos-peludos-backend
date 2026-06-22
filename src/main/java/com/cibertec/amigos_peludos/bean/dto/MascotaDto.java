package com.cibertec.amigos_peludos.bean.dto;

import com.cibertec.amigos_peludos.bean.entity.Estado;
import com.cibertec.amigos_peludos.bean.entity.TipoMascota;
import com.fasterxml.jackson.annotation.JsonInclude;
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
public class MascotaDto {

  private Long id;

  private String nombre;

  private TipoMascota tipo;

  private String edad;

  private String sexo;

  private String tamanio;

  private String descripcion;

  private String foto;

  private Estado estado;

  private String raza;

  private String etiqueta; // Nuevo, Urgente

  private String ubicacion;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private DuenoDto dueno;
}
