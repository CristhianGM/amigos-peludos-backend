package com.cibertec.amigos_peludos.service;

import com.cibertec.amigos_peludos.bean.entity.Adopcion;
import com.cibertec.amigos_peludos.persistence.AdopcionRepository;
import com.lowagie.text.Document;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import java.io.ByteArrayOutputStream;
import java.time.format.DateTimeFormatter;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ReporteExportService {

  private final AdopcionRepository adopcionRepository;

  public byte[] generarPdfAdopciones() {
    List<Adopcion> adopciones = adopcionRepository.findAll();
    try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
      Document document = new Document();
      PdfWriter.getInstance(document, out);
      document.open();
      Font title = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16);
      document.add(new Paragraph("Reporte de Adopciones - Amigos Peludos", title));
      document.add(new Paragraph(" "));
      PdfPTable table = new PdfPTable(6);
      table.addCell("ID");
      table.addCell("Solicitante");
      table.addCell("DNI");
      table.addCell("Mascota");
      table.addCell("Fecha");
      table.addCell("Estado");
      for (Adopcion a : adopciones) {
        table.addCell(String.valueOf(a.getId()));
        table.addCell(a.getNombreCompleto());
        table.addCell(a.getDni());
        table.addCell(a.getMascota() != null ? a.getMascota().getNombre() : "-");
        table.addCell(a.getFechaReserva() != null
            ? a.getFechaReserva().format(DateTimeFormatter.ISO_DATE) : "-");
        table.addCell(a.getEstadoSeguimiento() != null ? a.getEstadoSeguimiento().name() : "-");
      }
      document.add(table);
      document.close();
      return out.toByteArray();
    } catch (Exception e) {
      throw new RuntimeException("Error al generar PDF: " + e.getMessage());
    }
  }

  public String generarCsvAdopciones() {
    StringBuilder sb = new StringBuilder("id,solicitante,dni,email,mascota,fecha,estado\n");
    for (Adopcion a : adopcionRepository.findAll()) {
      sb.append(a.getId()).append(',')
          .append(seguro(a.getNombreCompleto())).append(',')
          .append(seguro(a.getDni())).append(',')
          .append(seguro(a.getEmail())).append(',')
          .append(a.getMascota() != null ? seguro(a.getMascota().getNombre()) : "").append(',')
          .append(a.getFechaReserva()).append(',')
          .append(a.getEstadoSeguimiento()).append('\n');
    }
    return sb.toString();
  }

  private String seguro(String valor) {
    if (valor == null) return "";
    return "\"" + valor.replace("\"", "\"\"") + "\"";
  }
}
