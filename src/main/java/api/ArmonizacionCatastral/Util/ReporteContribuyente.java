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

import api.ArmonizacionCatastral.Model.InformacionProcesada.Contribuyente.ContribuyenteResponse;

public class ReporteContribuyente {

    private SXSSFWorkbook workbook;
    private SXSSFSheet sheet;
    private String rutaArchivo;

    public ReporteContribuyente(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
        workbook = new SXSSFWorkbook();

        writeHeader();
    }

    private void writeHeader() {
        sheet = workbook.createSheet("CONTRIBUYENTES");

        Row row = sheet.createRow(0);
        CellStyle style = workbook.createCellStyle();

        Font font = workbook.createFont();
        font.setBold(true);
        font.setColor(IndexedColors.GREEN.index);
        style.setFont(font);
        createCellString(row, 0, "IDREGISTRO", style);
        createCellString(row, 1, "CODIGO DE CONTRIBUYENTE", style);
        createCellString(row, 2, "APELLIDO PATERNO", style);
        createCellString(row, 3, "APELLIDO MATERNO", style);
        createCellString(row, 4, "NOMBRES", style);
        createCellString(row, 5, "RAZON SOCIAL", style);
        createCellString(row, 6, "TIPO DE DOCUMENTO DE IDENTIDAD", style);
        createCellString(row, 7, "N° DOCUMENTO", style);
        createCellString(row, 8, "DOMICILIO FISCAL", style);
        createCellString(row, 9, "ESTADO PROCESO", style);
        createCellString(row, 10, "ESTADO REGISTRO", style);
        createCellString(row, 11, "OBSERVACIONES", style);
     }

    private void createCellString(Row row, int columnCount, String valueOfCell, CellStyle style) {
        Cell cell = row.createCell(columnCount);
        cell.setCellStyle(style);
        cell.setCellValue(valueOfCell);
    }

    public Integer AgregarRegistros(List<ContribuyenteResponse> lista, Integer contador) {
        return write(lista, contador);
    }

    private Integer write(List<ContribuyenteResponse> lista, Integer contador) {
        for (int i = 0; i < lista.size(); i++) {
            ContribuyenteResponse record = lista.get(i);
            Row row = sheet.createRow(contador++);
            row.createCell(0).setCellValue(record.getIdContribuyente());
            row.createCell(1).setCellValue(record.getCodigoContribuyente());
            row.createCell(2).setCellValue(record.getApellidoPaterno());
            row.createCell(3).setCellValue(record.getApellidoMaterno());
            row.createCell(4).setCellValue(record.getNombres());
            row.createCell(5).setCellValue(record.getRazonSocial());
            row.createCell(6).setCellValue(record.getTipoDocumento());
            row.createCell(7).setCellValue(record.getNumeroDocumento());
            row.createCell(8).setCellValue(record.getDomicilioFiscal());
            row.createCell(9).setCellValue(record.getNombreEstadoProceso());
            row.createCell(10).setCellValue(record.isEstado());
            row.createCell(11).setCellValue(record.getObservacionesReporte());
          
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
