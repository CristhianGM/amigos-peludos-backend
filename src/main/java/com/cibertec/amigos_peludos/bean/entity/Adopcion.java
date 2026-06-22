package com.cibertec.amigos_peludos.bean.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
@Table(name = "adopcion")
public class Adopcion implements Serializable {

  private static final long serialVersionUID = 1L;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id_adopcion")
  private Long id;

  @Column(name = "dni")
  private String dni;

  @Column(name = "nombre_completo")
  private String nombreCompleto;

  @Column(name = "telefono")
  private String telefono;

  @Column(name = "email")
  private String email;

  @Column(name = "fecha_reserva")
  private LocalDate fechaReserva;

  @Enumerated(EnumType.STRING)
  @Column(name = "estado_seguimiento")
  private EstadoSeguimiento estadoSeguimiento;

  @Column(length = 500, name = "notas_seguimiento")
  private String notasSeguimiento;

  @ManyToOne(fetch = FetchType.EAGER)
  @JoinColumn(name = "id_mascota")
  private Mascota mascota;


}
