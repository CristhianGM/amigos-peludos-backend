package com.cibertec.amigos_peludos.bean.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.io.Serializable;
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
@Table(name = "tb_mascota")
public class Mascota implements Serializable {

  private static final long serialVersionUID = 1L;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id_mascota")
  private Long id;

  @Column(nullable = false)
  private String nombre;

  @Enumerated(EnumType.STRING)
  @Column(name = "tipo")
  private TipoMascota tipo;

  @Column(name = "edad")
  private String edad;

  @Column(name = "sexo")
  private String sexo;

  @Column(name = "tamanio")
  private String tamanio;

  @Column(length = 1000, name = "descripcion")
  private String descripcion;

  @Column(name = "foto")
  private String foto;

  @Enumerated(EnumType.STRING)
  @Column(name = "estado")
  private Estado estado;

  @Column(name = "raza")
  private String raza;

  @Column(name = "etiqueta")
  private String etiqueta; // Nuevo, Urgente

  @Column(name = "ubicacion")
  private String ubicacion;

  @ManyToOne
  @JoinColumn(name = "dueno_id")
  private Dueno dueno;

}
