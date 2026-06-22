package com.cibertec.amigos_peludos.persistence;

import com.cibertec.amigos_peludos.bean.entity.Veterinario;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VeterinarioRepository extends JpaRepository<Veterinario, Long> {
  Optional<Veterinario> findByDni(String dni);
}
