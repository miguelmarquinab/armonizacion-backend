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
import api.ArmonizacionCatastral.Model.InformacionProcesada.predio.PredioResponse;

public class ReportePredio {

    private SXSSFWorkbook workbook;
    private SXSSFSheet sheet;
    private String rutaArchivo;

    public ReportePredio(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
        workbook = new SXSSFWorkbook();

        writeHeader();
    }

    private void writeHeader() {
        sheet = workbook.createSheet("PREDIO");

        Row row = sheet.createRow(0);
        CellStyle style = workbook.createCellStyle();

        Font font = workbook.createFont();
        font.setBold(true);
        font.setColor(IndexedColors.GREEN.index);
        style.setFont(font);

        createCellString(row, 0, "CODIGO DE PREDIO", style);
        createCellString(row, 1, "CODIGO DE CONTRIBUYENTE", style);
        createCellString(row, 2, "CODIGO DE VIA", style);
        createCellString(row, 3, "NOMBRE DE VIA", style);
        createCellString(row, 4, "NUMERO", style);
        createCellString(row, 5, "INTERIOR", style);
        createCellString(row, 6, "MANZANA", style);
        createCellString(row, 7, "LOTE", style);
        createCellString(row, 8, "CODIGO DE HU", style);
        createCellString(row, 9, "TIPO DE HU", style);
        createCellString(row, 10, "NOMBRE DE HU", style);
        createCellString(row, 11, "CODIGO DE USO", style);
        createCellString(row, 12, "NOMBRE DE USO", style);
        createCellString(row, 13, "CONDICIÓN DE PROPIETARIO", style);
        createCellString(row, 14, "CONDICIÓN DE PREDIO", style);
        createCellString(row, 15, "TIPO DE PREDIO", style);
        createCellString(row, 16, "AREA DE TERRENO", style);
        createCellString(row, 17, "ARANCEL", style);
        createCellString(row, 18, "AREA CONSTRUIDA", style);
        createCellString(row, 19, "AREA CONSTRUIDA COMUN", style);
        createCellString(row, 20, "AREA TERRENO COMUN", style);
        createCellString(row, 21, "FECHA DE ADQUISICION", style);
        createCellString(row, 22, "% CONDOMINO", style);
        createCellString(row, 23, "VALOR DE AREA CONSTRUIDA", style);
        createCellString(row, 24, "VALOR DE OTRAS INSTALACIONES", style);
        createCellString(row, 25, "VALOR DE PREDIO", style);
        createCellString(row, 26, "VALOR DE TERRENO", style);
        createCellString(row, 27, "ESTADO PROCESO", style);
        createCellString(row, 28, "ESTADO REGISTRO", style);
        createCellString(row, 29, "OBSERVACIONES", style);
        createCellString(row, 30, "CODIGO CATASTRAL", style);
        createCellString(row, 31, "CODIGO CATASTRAL NUEVO", style);
    }

    private void createCellString(Row row, int columnCount, String valueOfCell, CellStyle style) {
        Cell cell = row.createCell(columnCount);
        cell.setCellStyle(style);
        cell.setCellValue(valueOfCell);

    }

    public Integer AgregarRegistros(List<PredioResponse> lista, Integer contador) {
        return write(lista, contador);
    }

    private Integer write(List<PredioResponse> lista, Integer contador) {
        for (int i = 0; i < lista.size(); i++) {
            PredioResponse record = lista.get(i);
            Row row = sheet.createRow(contador++);
            row.createCell(0).setCellValue(record.getCodigoPredio());
            row.createCell(1).setCellValue(record.getCodigoContribuyente());
            row.createCell(2).setCellValue(record.getCodigoVia());
            row.createCell(3).setCellValue(record.getNombreVia());
            row.createCell(4).setCellValue(record.getNumero());
            row.createCell(5).setCellValue(record.getInterior());
            row.createCell(6).setCellValue(record.getManzana());
            row.createCell(7).setCellValue(record.getLote());
            row.createCell(8).setCellValue(record.getCodigoHabilitacionurbana());
            row.createCell(9).setCellValue(record.getTipoHabilitacionUrbana());
            row.createCell(10).setCellValue(record.getDescripcionHabilitacionUrbana());
            row.createCell(11).setCellValue(record.getCodigoUso());
            row.createCell(12).setCellValue(record.getDescripcionUso());
            row.createCell(13).setCellValue(record.getCondicionPropietario());
            row.createCell(14).setCellValue(record.getCondicionPredio());
            row.createCell(15).setCellValue(record.getTipoPredio());
            row.createCell(16).setCellValue(record.getAreaTerreno());
            row.createCell(17).setCellValue(record.getArancel());
            row.createCell(18).setCellValue(record.getAreaConstruida());
            row.createCell(19).setCellValue(record.getAreaConstruidaComun());
            row.createCell(20).setCellValue(record.getAreaTerrenocomun());
            row.createCell(21).setCellValue(record.getFechaAdquisicion());
            row.createCell(22).setCellValue(record.getPorcentajeCondomino());
            row.createCell(23).setCellValue(record.getValorAreaConstruida());
            row.createCell(24).setCellValue(record.getValorOtrasInstalaciones());
            row.createCell(25).setCellValue(record.getValorPredio());
            row.createCell(26).setCellValue(record.getValorTerreno());
            row.createCell(27).setCellValue(record.getNombreEstadoProceso());
            row.createCell(28).setCellValue(record.isEstado());
            row.createCell(29).setCellValue(record.getObservacionesReporte());
            row.createCell(30).setCellValue(record.getCodigoCatastral());
            row.createCell(31).setCellValue(record.getCodigoCatastralNuevo());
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
