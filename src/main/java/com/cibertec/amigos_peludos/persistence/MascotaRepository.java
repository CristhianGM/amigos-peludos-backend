package com.cibertec.amigos_peludos.persistence;

import com.cibertec.amigos_peludos.bean.entity.Estado;
import com.cibertec.amigos_peludos.bean.entity.Mascota;
import java.util.Collection;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface MascotaRepository extends JpaRepository<Mascota, Long>, JpaSpecificationExecutor<Mascota> {

  List<Mascota> findByEstado(Estado estado);
  List<Mascota> findByEstadoIn(Collection<Estado> estados);
  List<Mascota> findByDueno_Id(Long duenoId);
  long countByEstado(Estado estado);
}
