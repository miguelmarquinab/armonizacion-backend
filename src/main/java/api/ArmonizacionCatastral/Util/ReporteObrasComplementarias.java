package api.ArmonizacionCatastral.Util;

import api.ArmonizacionCatastral.Model.InformacionProcesada.ObrasComplementarias.ObrasComplementariaResponse;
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

public class ReporteObrasComplementarias {

    private SXSSFWorkbook workbook;
    private SXSSFSheet sheet;
    private String rutaArchivo;

    public ReporteObrasComplementarias(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
        workbook = new SXSSFWorkbook();

        writeHeader();
    }

    private void writeHeader() {
        sheet = workbook.createSheet("HABILITACION URBANA");

        Row row = sheet.createRow(0);
        CellStyle style = workbook.createCellStyle();

        Font font = workbook.createFont();
        font.setBold(true);
        font.setColor(IndexedColors.GREEN.index);
        style.setFont(font);

        createCellString(row, 0, "CODIGO DE OBRA COMPLEMENTARIA", style);
        createCellString(row, 1, "CODIGO DE CONTRIBUYENTE", style);
        createCellString(row, 2, "CODIGO DE PREDIO", style);
        createCellString(row, 3, "DESCRIPCION DE OBRA MAESTRO", style);
        createCellString(row, 4, "ESTADO REGISTRO", style);
        createCellString(row, 5, "ESTADO PROCESO", style);
        createCellString(row, 6, "OBSERVACIONES", style);
    }

    private void createCellString(Row row, int columnCount, String valueOfCell, CellStyle style) {
        Cell cell = row.createCell(columnCount);
        cell.setCellStyle(style);
        cell.setCellValue(valueOfCell);

    }

    public Integer AgregarRegistros(List<ObrasComplementariaResponse> lista, Integer contador) {
        return write(lista, contador);
    }

    private Integer write(List<ObrasComplementariaResponse> lista, Integer contador) {
        for (int i = 0; i < lista.size(); i++) {

            ObrasComplementariaResponse record = lista.get(i);
            Row row = sheet.createRow(contador++);
            row.createCell(0).setCellValue(record.getCodigoObrascom_maestro());
            row.createCell(1).setCellValue(record.getCodigoContribuyente());
            row.createCell(2).setCellValue(record.getCodigoPredio());
            row.createCell(3).setCellValue(record.getDescripcionObrascom_maestro());
            row.createCell(4).setCellValue(record.getNombreEstado());
            row.createCell(5).setCellValue(record.getNombreEstadoProceso());
            row.createCell(6).setCellValue(record.getObservacionesReporte());

        }
        return contador;
    }

    public void FinalizarExcel() throws IOException {

        FileOutputStream outputStream = new FileOutputStream(this.rutaArchivo);
        try {
            workbook.write(outputStream);
        } catch (Exception e) {
            outputStream.close();
            workbook.close();
            workbook.dispose();
            System.out.println(e);
        } finally {
            outputStream.close();
            workbook.close();
            workbook.dispose();
        }
    }

}
