package api.ArmonizacionCatastral.Util;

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
import api.ArmonizacionCatastral.Model.InformacionProcesada.habilitacionurbana.HabilitacionUrbanaResponse;
 
public class ReporteHabilitacionUrbana {

    private SXSSFWorkbook workbook;
    private SXSSFSheet sheet;
    private String rutaArchivo;

    public ReporteHabilitacionUrbana(String rutaArchivo) {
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

        createCellString(row, 0, "CODIGO DE HABILITACION", style);
        createCellString(row, 1, "TIPO DE HABILITACION", style);
        createCellString(row, 2, "NOMBRE HABILITACION", style);
        createCellString(row, 3, "OBSERVACIONES", style);
        createCellString(row, 4, "ESTADO", style);
        createCellString(row, 5, "ESTADO PROCESO", style);
    }

    private void createCellString(Row row, int columnCount, String valueOfCell, CellStyle style) {
        Cell cell = row.createCell(columnCount);
        cell.setCellStyle(style);
        cell.setCellValue(valueOfCell);

    }

    public Integer AgregarRegistros(List<HabilitacionUrbanaResponse> lista, Integer contador) {
        return write(lista, contador);
    }

    private Integer write(List<HabilitacionUrbanaResponse> lista, Integer contador) {
        for (int i = 0; i < lista.size(); i++) {

            HabilitacionUrbanaResponse record = lista.get(i);
            Row row = sheet.createRow(contador++);

            row.createCell(0).setCellValue(record.getCodigoHabilitacionUrbana());
            row.createCell(1).setCellValue(record.getTipoHabilitacionUrbana());
            row.createCell(2).setCellValue(record.getDescripcion());
            row.createCell(3).setCellValue(record.getNombreEstadoProceso());
            row.createCell(4).setCellValue(record.getEstado());
            row.createCell(5).setCellValue(record.getObservacionesReporte());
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
