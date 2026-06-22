package com.cibertec.amigos_peludos.persistence;

import com.cibertec.amigos_peludos.bean.entity.Adopcion;
import com.cibertec.amigos_peludos.bean.entity.EstadoSeguimiento;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdopcionRepository extends JpaRepository<Adopcion, Long> {

  long countByEstadoSeguimiento(EstadoSeguimiento estadoSeguimiento);
  List<Adopcion> findByEmailOrderByFechaReservaDesc(String email);
}
