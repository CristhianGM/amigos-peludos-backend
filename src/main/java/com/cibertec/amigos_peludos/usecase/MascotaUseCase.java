package com.cibertec.amigos_peludos.usecase;

import com.cibertec.amigos_peludos.bean.dto.MascotaDto;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public interface MascotaUseCase {

  MascotaDto Registrar(MascotaDto request);

  MascotaDto Actualizar(MascotaDto request, Long id);

  boolean Eliminar(Long id);

  List<MascotaDto> Listar();

  List<MascotaDto> ListarDisponibles();

  MascotaDto BuscarPorId(Long id);
}
