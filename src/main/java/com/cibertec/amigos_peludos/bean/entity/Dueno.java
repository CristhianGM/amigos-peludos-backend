package com.cibertec.amigos_peludos.bean.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Set;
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
@Table(name = "dueno")
public class Dueno implements Serializable {

  private static final long serialVersionUID = 1L;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id_dueno")
  private Long id;

  @Column(unique = true, nullable = false)
  private String dni;

  @Column(name = "nombre")
  private String nombre;

  @Column(unique = true, nullable = false)
  private String email;

  @Column(name = "telefono")
  private String telefono;

  @Column(name = "fecha_registro")
  private LocalDate fechaRegistro;

  @JsonIgnore
  @OneToMany(mappedBy = "dueno", fetch = FetchType.EAGER, cascade = CascadeType.ALL, orphanRemoval = true)
  private Set<MascotaDueno> mascotas;

}
















