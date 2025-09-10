package api.ArmonizacionCatastral.Util;

import api.ArmonizacionCatastral.Model.InformacionProcesada.ConsolidadoTotalRegistros;
import api.ArmonizacionCatastral.Model.InformacionProcesada.ConsolidadoTotalRegistrosEstado;
import api.ArmonizacionCatastral.Model.InformacionProcesada.ConsolidadoTotalRegistrosInconsistencias;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;

public class ReporteConsolidadoProcesoInconsistencia {

    private SXSSFWorkbook workbook;
    private SXSSFSheet sheet;
    private String rutaArchivo;

    public ReporteConsolidadoProcesoInconsistencia(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
        workbook = new SXSSFWorkbook();
        writeHeader("CONSOLIDADO REGISTROS", 1);
    }

    private void writeHeader(String nombreHoja, Integer proceso) {
        sheet = workbook.createSheet(nombreHoja);
        Row row = sheet.createRow(0);
        CellStyle style = workbook.createCellStyle();

        Font font = workbook.createFont();
        font.setBold(true);
        font.setColor(IndexedColors.GREEN.index);
        style.setFont(font);

        if (proceso.equals(1)) {
            createCellString(row, 0, "TABLA", style);
            createCellString(row, 1, "CANTIDAD REGISTRO", style);
        } else if (proceso.equals(2)) {
            createCellString(row, 0, "TABLA", style);
            createCellString(row, 1, "ESTADO", style);
            createCellString(row, 2, "CANTIDAD REGISTRO", style);
        } else {
            createCellString(row, 0, "TABLA", style);
            createCellString(row, 1, "COLUMNA VALIDADA", style);
            createCellString(row, 2, "TIPO DE VALIDACION ", style);
            createCellString(row, 3, "CANTIDAD REGISTRO", style);
        }

    }

    private void createCellString(Row row, int columnCount, String valueOfCell, CellStyle style) {
        Cell cell = row.createCell(columnCount);
        cell.setCellStyle(style);
        cell.setCellValue(valueOfCell);

    }

    public void AgregarRegistrosPrincipal(List<ConsolidadoTotalRegistros> lista, String nombreHoja, Integer proceso) {
 
        writePrincipal(lista);
        System.out.println("LLEGO A writePrincipal");
    }

    public void AgregarRegistrosEstados(List<ConsolidadoTotalRegistrosEstado> lista, String nombreHoja, Integer proceso) {
        writeHeader(nombreHoja, proceso);
        writeEstado(lista);
    }

    public void AgregarRegistrosInconsistencias(List<ConsolidadoTotalRegistrosInconsistencias> lista, String nombreHoja, Integer proceso) {
        writeHeader(nombreHoja, proceso);
        writeInconsistencias(lista);
    }

    private void writePrincipal(List<ConsolidadoTotalRegistros> lista) {
        for (int i = 0; i < lista.size(); i++) {
            ConsolidadoTotalRegistros record = lista.get(i);
            Row row = sheet.createRow(i + 1);
            row.createCell(0).setCellValue(record.getTipo_tabla());
            row.createCell(1).setCellValue(record.getCantidad_registros());
        }
    }

    private void writeEstado(List<ConsolidadoTotalRegistrosEstado> lista) {
        for (int i = 0; i < lista.size(); i++) {
            ConsolidadoTotalRegistrosEstado record = lista.get(i);
            Row row = sheet.createRow(i + 1);
            row.createCell(0).setCellValue(record.getTipo_tabla());
            row.createCell(1).setCellValue(record.getEstado());
            row.createCell(2).setCellValue(record.getCantidad_registros());
        }
    }

    private void writeInconsistencias(List<ConsolidadoTotalRegistrosInconsistencias> lista) {
        for (int i = 0; i < lista.size(); i++) {
            ConsolidadoTotalRegistrosInconsistencias record = lista.get(i);
            Row row = sheet.createRow(i + 1);
            row.createCell(0).setCellValue(record.getTipo_tabla());
            row.createCell(1).setCellValue(record.getColumna_validada());
            row.createCell(2).setCellValue(record.getTipo_validacion());
            row.createCell(3).setCellValue(record.getCantidad_registros());

        }
    }

    public void FinalizarExcel() throws IOException {

        FileOutputStream outputStream = new FileOutputStream(this.rutaArchivo);
        try {
            workbook.write(outputStream);
        } catch (Exception e) {
            outputStream.close();
            workbook.close();
            workbook.dispose();

        } finally {
            outputStream.close();
            workbook.close();
            workbook.dispose();
        }
    }

}
