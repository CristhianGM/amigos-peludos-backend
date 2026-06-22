package com.cibertec.amigos_peludos.usecase;

import com.cibertec.amigos_peludos.bean.dto.DuenoDto;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public interface DuenoUseCase {

  DuenoDto Registrar(DuenoDto request);

  DuenoDto Actualizar(DuenoDto request, Long id);

  boolean Eliminar(Long id);

  List<DuenoDto> Listar();

  DuenoDto BuscarPorId(Long id);
}
