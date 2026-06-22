package com.cibertec.amigos_peludos.controller;

import com.cibertec.amigos_peludos.bean.dto.ReporteResumenDto;
import com.cibertec.amigos_peludos.bean.entity.Estado;
import com.cibertec.amigos_peludos.bean.entity.EstadoSeguimiento;
import com.cibertec.amigos_peludos.persistence.AdopcionRepository;
import com.cibertec.amigos_peludos.persistence.DuenoRepository;
import com.cibertec.amigos_peludos.persistence.MascotaRepository;
import com.cibertec.amigos_peludos.persistence.VeterinarioRepository;
import com.cibertec.amigos_peludos.service.ReporteExportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/reportes")
@RequiredArgsConstructor
public class ReporteController {

  private final MascotaRepository mascotaRepository;
  private final AdopcionRepository adopcionRepository;
  private final DuenoRepository duenoRepository;
  private final VeterinarioRepository veterinarioRepository;
  private final ReporteExportService reporteExportService;

  @GetMapping("/resumen")
  public ReporteResumenDto resumen() {
    return ReporteResumenDto.builder()
        .totalMascotas(mascotaRepository.count())
        .mascotasEnAdopcion(mascotaRepository.countByEstado(Estado.EN_ADOPCION))
        .mascotasAdoptadas(mascotaRepository.countByEstado(Estado.ADOPTADO))
        .totalAdopciones(adopcionRepository.count())
        .adopcionesPendientes(adopcionRepository.countByEstadoSeguimiento(EstadoSeguimiento.PENDIENTE))
        .adopcionesEnSeguimiento(adopcionRepository.countByEstadoSeguimiento(EstadoSeguimiento.EN_SEGUIMIENTO))
        .totalDuenos(duenoRepository.count())
        .totalVeterinarios(veterinarioRepository.count())
        .build();
  }

  @GetMapping("/adopciones/pdf")
  public ResponseEntity<byte[]> adopcionesPdf() {
    byte[] pdf = reporteExportService.generarPdfAdopciones();
    return ResponseEntity.ok()
        .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=adopciones.pdf")
        .contentType(MediaType.APPLICATION_PDF)
        .body(pdf);
  }

  @GetMapping("/adopciones/csv")
  public ResponseEntity<String> adopcionesCsv() {
    return ResponseEntity.ok()
        .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=adopciones.csv")
        .contentType(MediaType.parseMediaType("text/csv"))
        .body(reporteExportService.generarCsvAdopciones());
  }
}
