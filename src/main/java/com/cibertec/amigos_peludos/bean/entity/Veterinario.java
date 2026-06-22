package com.cibertec.amigos_peludos.bean.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "veterinario")
public class Veterinario implements Serializable {

  private static final long serialVersionUID = 1L;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id_veterinario")
  private Long id;

  @Column(unique = true, nullable = false)
  private String dni;

  @Column(name = "nombre")
  private String nombre;

  @Column(name = "especialidad")
  private String especialidad;

  @Column(name = "clinica")
  private String clinica;

  @Column(name = "calificacion")
  private Double calificacion;

  @Column(name = "resenas")
  private Integer resenas;

  @Column(name = "foto")
  private String foto;

  @Column(name = "fecha_registro")
  private LocalDate fechaRegistro;

  @Column(columnDefinition = "TEXT")
  private String pacientesFrecuentes;

}
















