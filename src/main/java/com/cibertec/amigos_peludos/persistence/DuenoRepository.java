package com.cibertec.amigos_peludos.persistence;

import com.cibertec.amigos_peludos.bean.entity.Dueno;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DuenoRepository extends JpaRepository<Dueno, Long> {

  Optional<Dueno> findByDni(String dni);
  Optional<Dueno> findByEmail(String email);

}
