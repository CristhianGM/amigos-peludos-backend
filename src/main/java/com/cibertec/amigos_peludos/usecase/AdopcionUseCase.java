package com.cibertec.amigos_peludos.usecase;

import com.cibertec.amigos_peludos.bean.dto.AdopcionDto;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public interface AdopcionUseCase {

  AdopcionDto Registrar(AdopcionDto request);

  AdopcionDto Actualizar(AdopcionDto request, Long id);

  boolean Eliminar(Long id);

  List<AdopcionDto> Listar();

  List<AdopcionDto> ListarPorEmail(String email);

  AdopcionDto BuscarPorId(Long id);
}
