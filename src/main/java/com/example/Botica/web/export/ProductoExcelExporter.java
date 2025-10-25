package com.example.Botica.web.export;

import com.example.Botica.domain.Producto;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

public final class ProductoExcelExporter {

  private ProductoExcelExporter() {}

  public static byte[] export(List<Producto> productos) throws IOException {
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {

      Sheet sheet = wb.createSheet("Productos");

      // Estilos
      Font headerFont = wb.createFont();
      headerFont.setBold(true);
      CellStyle headerStyle = wb.createCellStyle();
      headerStyle.setFont(headerFont);
      headerStyle.setAlignment(HorizontalAlignment.CENTER);

      CellStyle money = wb.createCellStyle();
      DataFormat df = wb.createDataFormat();
      money.setDataFormat(df.getFormat("#,##0.00"));

      // Encabezados
      Row h = sheet.createRow(0);
      String[] cols = {
          "ID", "Nombre", "Categoría", "Precio", "Precio Regular",
          "Destacado", "Promoción Activa", "Descripción", "Imagen URL"
      };
      for (int i = 0; i < cols.length; i++) {
        Cell c = h.createCell(i);
        c.setCellValue(cols[i]);
        c.setCellStyle(headerStyle);
      }

      // Filas
      int rowIdx = 1;
      for (Producto p : productos) {
        Row r = sheet.createRow(rowIdx++);

        // ID
        if (p.getId() != null) r.createCell(0).setCellValue(p.getId());

        // Nombre
        r.createCell(1).setCellValue(safe(p.getNombre()));

        // Categoría
        r.createCell(2).setCellValue(safe(p.getCategoria()));

        // Precio
        Cell cPrecio = r.createCell(3);
        setMoney(cPrecio, p.getPrecio(), money);

        // Precio Regular
        Cell cPrecioReg = r.createCell(4);
        setMoney(cPrecioReg, p.getPrecioRegular(), money);

        // Destacado
        r.createCell(5).setCellValue(p.isDestacado() ? "Sí" : "No");

        // Promoción Activa (nota: boolean -> isPromoActiva())
        r.createCell(6).setCellValue(p.isPromoActiva() ? "Sí" : "No");

        // Descripción
        r.createCell(7).setCellValue(safe(p.getDescripcion()));

        // Imagen URL
        r.createCell(8).setCellValue(safe(p.getImagenUrl()));
      }

      // Auto-size
      for (int i = 0; i < cols.length; i++) sheet.autoSizeColumn(i);

      wb.write(out);
      return out.toByteArray();
    }
  }

  private static void setMoney(Cell cell, BigDecimal value, CellStyle style) {
    if (value == null) {
      cell.setBlank();
    } else {
      cell.setCellValue(value.doubleValue());
      cell.setCellStyle(style);
    }
  }

  private static String safe(String s) { return s == null ? "" : s; }
}
