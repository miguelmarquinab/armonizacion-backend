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
import api.ArmonizacionCatastral.Model.InformacionProcesada.construcciones.ConstruccionesResponse;

public class ReporteConstruccion {

    private SXSSFWorkbook workbook;
    private SXSSFSheet sheet;
    private String rutaArchivo;

    public ReporteConstruccion(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
        workbook = new SXSSFWorkbook();

        writeHeader();
    }

    private void writeHeader() {
        sheet = workbook.createSheet("CONSTRUCCIONES");

        Row row = sheet.createRow(0);
        CellStyle style = workbook.createCellStyle();

        Font font = workbook.createFont();
        font.setBold(true);
        font.setColor(IndexedColors.GREEN.index);
        style.setFont(font);

        createCellString(row, 0, "CODIGO CONTRIBUYENTE", style);
        createCellString(row, 1, "CODIGO PREDIO", style);
        createCellString(row, 2, "NIVEL", style);
        createCellString(row, 3, "AÑO DE CONSTRUCCION", style);
        createCellString(row, 4, "CLASIFICACION", style);
        createCellString(row, 5, "MATERIAL PREDOMINANTE", style);
        createCellString(row, 6, "ESTADO DE CONSERVACION", style);
        createCellString(row, 7, "CAT. MUROS COLUMNAS", style);
        createCellString(row, 8, "CAT. TECHOS", style);
        createCellString(row, 9, "CAT. PISOS", style);
        createCellString(row, 10, "CAT. PUERTAS VENTANAS", style);
        createCellString(row, 11, "CAT. REVESTIMIENTO", style);
        createCellString(row, 12, "CAT. BAÑOS", style);
        createCellString(row, 13, "CAT. INSTALACIONES", style);
        createCellString(row, 14, "AREA CONSTRUIDA COMUN", style);
        createCellString(row, 15, "AREA CONSTRUIDA PROPIA", style);
        createCellString(row, 16, "VALOR UNITARIO", style);
        createCellString(row, 17, "VALOR INCREMENTO", style);
        createCellString(row, 18, "DEPRECIACION (%)", style);
        createCellString(row, 19, "VALOR TOTAL NIVEL", style);
        createCellString(row, 20, "AREA COMUN (%)", style);
        createCellString(row, 21, "ESTADO PROCESO", style);
        createCellString(row, 22, "ESTADO REGISTRO", style);
        createCellString(row, 23, "OBSERVACIONES", style);

    }

    private void createCellString(Row row, int columnCount, String valueOfCell, CellStyle style) {
        Cell cell = row.createCell(columnCount);
        cell.setCellStyle(style);
        cell.setCellValue(valueOfCell);

    }

    public Integer AgregarRegistros(List<ConstruccionesResponse> lista, Integer contador) {
        return write(lista, contador);
    }

    private Integer write(List<ConstruccionesResponse> lista, Integer contador) {
        for (int i = 0; i < lista.size(); i++) {
            ConstruccionesResponse record = lista.get(i);
            Row row = sheet.createRow(contador++);
            row.createCell(0).setCellValue(record.getCodigoContribuyente());
            row.createCell(1).setCellValue(record.getCodigoPredio());
            row.createCell(2).setCellValue(record.getNivel());
            row.createCell(3).setCellValue(record.getAnioConstruccion());
            row.createCell(4).setCellValue(record.getClasificacion());
            row.createCell(5).setCellValue(record.getMaterialPredominante());
            row.createCell(6).setCellValue(record.getEstadoConservacion());
            row.createCell(7).setCellValue(record.getCategoriaMurosColumnas());
            row.createCell(8).setCellValue(record.getCategoriaTechos());
            row.createCell(9).setCellValue(record.getCategoriaPisos());
            row.createCell(10).setCellValue(record.getCategoriaPuertasVentanas());
            row.createCell(11).setCellValue(record.getCategoriaRevestimientos());
            row.createCell(12).setCellValue(record.getCategoriaBanios());
            row.createCell(13).setCellValue(record.getCategoriaInstalaciones());
            row.createCell(14).setCellValue(record.getAreaConstruidaComun());
            row.createCell(15).setCellValue(record.getAreaConstruidaPropia());
            row.createCell(16).setCellValue(record.getValorUnitario());
            row.createCell(17).setCellValue(record.getValorIncremento());
            row.createCell(18).setCellValue(record.getPorcentajeDepreciacion());
            row.createCell(19).setCellValue(record.getValorTotalNivel());
            row.createCell(20).setCellValue(record.getPorcentajeAreaComun());
             row.createCell(21).setCellValue(record.getNombreEstadoProceso());
            row.createCell(22).setCellValue(record.getEstado());
            row.createCell(23).setCellValue(record.getObservacionesReporte());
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

        } finally {
            outputStream.close();
            workbook.close();
            workbook.dispose();
        }
    }

}
