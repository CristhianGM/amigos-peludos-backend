package com.cibertec.amigos_peludos.usecase;

import com.cibertec.amigos_peludos.bean.dto.VeterinarioDto;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public interface VeterinarioUseCase {

  VeterinarioDto Registrar(VeterinarioDto request);

  VeterinarioDto Actualizar(VeterinarioDto request, Long id);

  boolean Eliminar(Long id);

  List<VeterinarioDto> Listar();

  VeterinarioDto BuscarPorId(Long id);
}
