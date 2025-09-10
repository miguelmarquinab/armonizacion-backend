package api.ArmonizacionCatastral.Util;

import api.ArmonizacionCatastral.Model.InformacionProcesada.ConsolidadoProcesoRequest;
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

public class ReporteConsolidadoProceso {

    private SXSSFWorkbook workbook;
    private SXSSFSheet sheet;
    private String rutaArchivo;

    public ReporteConsolidadoProceso(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
        workbook = new SXSSFWorkbook();

        writeHeader();
    }

    private void writeHeader() {
        sheet = workbook.createSheet("CONSOLIDADO DISTRITO");

        Row row = sheet.createRow(0);
        CellStyle style = workbook.createCellStyle();

        Font font = workbook.createFont();
        font.setBold(true);
        font.setColor(IndexedColors.GREEN.index);
        style.setFont(font);

        createCellString(row, 0, "IDCARGA", style);
        createCellString(row, 1, "IDREGISTRO", style);
        createCellString(row, 2, "CODIGOCONTRIBUYENTE", style);
        createCellString(row, 3, "NUMERODOCUMENTO", style);
        createCellString(row, 4, "APELLIDOPATERNO", style);
        createCellString(row, 5, "APELLIDOMATERNO", style);
        createCellString(row, 6, "NOMBRES", style);
        createCellString(row, 7, "RAZON SOCIAL", style);
        createCellString(row, 8, "CODIGOPREDIO", style);
        createCellString(row, 9, "CODIGOVIA", style);
        createCellString(row, 10, "TIPOVIA", style);
        createCellString(row, 11, "NOMBREVIA", style);
        createCellString(row, 12, "ESTADOPROCESOVIA", style);
        createCellString(row, 13, "CODIGOHABILITACIONURBANA", style);
        createCellString(row, 14, "TIPOHABILITACIONURBANA", style);
        createCellString(row, 15, "DESCRIPCION", style);
        createCellString(row, 16, "ESTADO_HABILITACION_URBANA", style);
        createCellString(row, 17, "MANZANA", style);
        createCellString(row, 18, "LOTE", style);
        createCellString(row, 19, "NUMERO", style);
        createCellString(row, 20, "INTERIOR", style);
        createCellString(row, 21, "CODHABURBMZLT", style);
        createCellString(row, 22, "HUVIANUMERO", style);
        createCellString(row, 23, "CONDICIONPREDIO", style);
        createCellString(row, 24, "FECHAADQUISICION", style);
        createCellString(row, 25, "CODIGOUSO", style);
        createCellString(row, 26, "DESCRIPCIONUSO", style);
        createCellString(row, 27, "TIPOPREDIO", style);
        createCellString(row, 28, "CONDICIONPROPIETARIO", style);
        createCellString(row, 29, "PORCENTAJECONDOMINO", style);
        createCellString(row, 30, "AREATERRENO", style);
        createCellString(row, 31, "AREATERRENOCOMUN", style);
        createCellString(row, 32, "ARANCEL", style);
        createCellString(row, 33, "VALORTERRENO", style);
        createCellString(row, 34, "AREACONSTRUIDA", style);
        createCellString(row, 35, "AREACONSTRUIDACOMUN", style);
        createCellString(row, 36, "VALORAREACONSTRUIDA", style);
        createCellString(row, 37, "VALOROTRASINSTALACIONES", style);
        createCellString(row, 38, "VALORPREDIO", style);
        createCellString(row, 39, "VALOR_A_COMPARAR_AREACONSTRUCCIONES", style);
        createCellString(row, 40, "UBICADO_HUVIANUMERO", style);
        createCellString(row, 41, "UBICADO_HUMANZANALOTE", style);
        createCellString(row, 42, "CODIGO_CATASTRAL", style);
        createCellString(row, 43, "CODIGO_CATASTRAL_NUEVO", style);
        createCellString(row, 44, "CODIGO HU_MANZANA_LOTE", style);
        createCellString(row, 45, "CODIGO HU_VIA_NUMERO", style);

    }

    private void createCellString(Row row, int columnCount, String valueOfCell, CellStyle style) {
        Cell cell = row.createCell(columnCount);
        cell.setCellStyle(style);
        cell.setCellValue(valueOfCell);

    }

    public Integer AgregarRegistros(List<ConsolidadoProcesoRequest> lista, Integer contador) {
        return write(lista, contador);
    }

    private Integer write(List<ConsolidadoProcesoRequest> lista, Integer contador) {
        for (int i = 0; i < lista.size(); i++) {
            ConsolidadoProcesoRequest record = lista.get(i);
            Row row = sheet.createRow(contador++);
            row.createCell(0).setCellValue(record.getIdCarga());
            row.createCell(1).setCellValue(record.getIdRegistro());
            row.createCell(2).setCellValue(record.getCodigoContribuyente());
            row.createCell(3).setCellValue(record.getNumeroDocumento());
            row.createCell(4).setCellValue(record.getApellidoPaterno());
            row.createCell(5).setCellValue(record.getApellidoMaterno());
            row.createCell(6).setCellValue(record.getNombres());
            //row.createCell(7).setCellValue(record.getRazonSocial());
            row.createCell(8).setCellValue(record.getCodigoPredio());
            row.createCell(9).setCellValue(record.getCodigoVia());
            row.createCell(10).setCellValue(record.getTipoVia());
            row.createCell(11).setCellValue(record.getNombreVia());
            row.createCell(12).setCellValue(record.getEstadoProcesoVia());
            row.createCell(13).setCellValue(record.getCodigoHabilitacionUrbana());
            row.createCell(14).setCellValue(record.getTipoHabilitacionUrbana());
            row.createCell(15).setCellValue(record.getDescripcion());
            row.createCell(16).setCellValue(record.getEstadoHabilitacionUrbana());
            row.createCell(17).setCellValue(record.getManzana());
            row.createCell(18).setCellValue(record.getLote());
            row.createCell(19).setCellValue(record.getNumero());
            row.createCell(20).setCellValue(record.getInterior());
            row.createCell(21).setCellValue(record.getCodhaburbmzlt());
            row.createCell(22).setCellValue(record.getHuvianumero());
            row.createCell(23).setCellValue(record.getCondicionPredio());
            row.createCell(24).setCellValue(record.getFechaAdquisicion());
            row.createCell(25).setCellValue(record.getCodigoUso());
            row.createCell(26).setCellValue(record.getDescripcionUso());
            row.createCell(27).setCellValue(record.getTipoPredio());
            row.createCell(28).setCellValue(record.getCondicionPropietario());
            row.createCell(29).setCellValue(record.getPorcentajeCondomino());
            row.createCell(30).setCellValue(record.getAreaTerreno());
            row.createCell(31).setCellValue(record.getAreaTerrenoComun());
            row.createCell(32).setCellValue(record.getArancel());
            row.createCell(33).setCellValue(record.getValorTerreno());
            row.createCell(34).setCellValue(record.getAreaConstruida());
            row.createCell(35).setCellValue(record.getAreaConstruidaComun());
            row.createCell(36).setCellValue(record.getValorCreaConstruida());
            row.createCell(37).setCellValue(record.getValorCtrasInstalaciones());
            row.createCell(38).setCellValue(record.getValorPredio());
            row.createCell(39).setCellValue(record.getValor_a_comparar_areaconstrucciones());
            row.createCell(40).setCellValue(record.getUbicado_huvianumero());
            row.createCell(41).setCellValue(record.getUbicado_humanzanalote());
            row.createCell(42).setCellValue(record.getCodigocatastral());
            row.createCell(43).setCellValue(record.getCodigocatastral_nuevo());
            row.createCell(44).setCellValue(record.getCodigo_hu_manzana_lote());
            row.createCell(45).setCellValue(record.getCodigo_hu_via_numero());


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
