package api.ArmonizacionCatastral.Util;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.streaming.SXSSFSheet;

import api.ArmonizacionCatastral.Model.InformacionProcesada.ConsolidadoProcesoRequest;


public class ReporteConsolidadoProcesoV2 {

    private final SXSSFSheet sheet;

    public ReporteConsolidadoProcesoV2(SXSSFSheet sheet) {
        this.sheet = sheet;
    }

    // =====================
    // CABECERA DE LA HOJA
    // =====================
    public int escribirCabecera(int rowIndex) {
        Row row = sheet.createRow(rowIndex);
        int c = 0;
        row.createCell(c++).setCellValue("idcarga");
        row.createCell(c++).setCellValue("idregistro");
        row.createCell(c++).setCellValue("codigocontribuyente");
        row.createCell(c++).setCellValue("numerodocumento");
        row.createCell(c++).setCellValue("apellidopaterno");
        row.createCell(c++).setCellValue("apellidomaterno");
        row.createCell(c++).setCellValue("nombres");
        row.createCell(c++).setCellValue("codigopredio");
        row.createCell(c++).setCellValue("codigovia");
        row.createCell(c++).setCellValue("tipovia");
        row.createCell(c++).setCellValue("nombrevia");
        row.createCell(c++).setCellValue("estadoprocesovia");
        row.createCell(c++).setCellValue("codigohabilitacionurbana");
        row.createCell(c++).setCellValue("tipohabilitacionurbana");
        row.createCell(c++).setCellValue("descripcion");
        row.createCell(c++).setCellValue("estadohabilitacionurbana");
        row.createCell(c++).setCellValue("codigohu_predio");
        row.createCell(c++).setCellValue("descripcionhu_predio");
        row.createCell(c++).setCellValue("manzana");
        row.createCell(c++).setCellValue("lote");
        row.createCell(c++).setCellValue("numero");
        row.createCell(c++).setCellValue("interior");
        row.createCell(c++).setCellValue("codhaburbmzlt");
        row.createCell(c++).setCellValue("huvianumero");
        row.createCell(c++).setCellValue("condicionpredio");
        row.createCell(c++).setCellValue("fechaadquisicion");
        row.createCell(c++).setCellValue("codigouso");
        row.createCell(c++).setCellValue("descripcionuso");
        row.createCell(c++).setCellValue("tipopredio");
        row.createCell(c++).setCellValue("condicionpropietario");
        row.createCell(c++).setCellValue("porcentajecondomino");
        row.createCell(c++).setCellValue("areaterreno");
        row.createCell(c++).setCellValue("areaterrenocomun");
        row.createCell(c++).setCellValue("arancel");
        row.createCell(c++).setCellValue("valorterreno");
        row.createCell(c++).setCellValue("areaconstruida");
        row.createCell(c++).setCellValue("areaconstruidacomun");
        row.createCell(c++).setCellValue("valorareaconstruida");
        row.createCell(c++).setCellValue("valorotrasinstalaciones");
        row.createCell(c++).setCellValue("valorpredio");
        row.createCell(c++).setCellValue("valor_a_comparar_areaconstrucciones");
        row.createCell(c++).setCellValue("ubicado_huvianumero");
        row.createCell(c++).setCellValue("ubicado_humanzanalote");
        row.createCell(c++).setCellValue("totalcarga");
        row.createCell(c++).setCellValue("codigocatastral");
        row.createCell(c++).setCellValue("codigocatastral_nuevo");
        row.createCell(c++).setCellValue("codigo_hu_manzana_lote");
        row.createCell(c++).setCellValue("codigo_hu_via_numero");
        return rowIndex + 1;
    }

    // =====================
    // UNA FILA DE DATOS
    // =====================
    public int escribirFila(ConsolidadoProcesoRequest x, int rowIndex) {
        Row row = sheet.createRow(rowIndex);
        int c = 0;
        row.createCell(c++).setCellValue(x.getIdCarga());
        row.createCell(c++).setCellValue(x.getIdRegistro());
        row.createCell(c++).setCellValue(nvl(x.getCodigoContribuyente()));
        row.createCell(c++).setCellValue(nvl(x.getNumeroDocumento()));
        row.createCell(c++).setCellValue(nvl(x.getApellidoPaterno()));
        row.createCell(c++).setCellValue(nvl(x.getApellidoMaterno()));
        row.createCell(c++).setCellValue(nvl(x.getNombres()));
        row.createCell(c++).setCellValue(nvl(x.getCodigoPredio()));
        row.createCell(c++).setCellValue(nvl(x.getCodigoVia()));
        row.createCell(c++).setCellValue(nvl(x.getTipoVia()));
        row.createCell(c++).setCellValue(nvl(x.getNombreVia()));
        row.createCell(c++).setCellValue(nvl(x.getEstadoProcesoVia()));
        row.createCell(c++).setCellValue(nvl(x.getCodigoHabilitacionUrbana()));
        row.createCell(c++).setCellValue(nvl(x.getTipoHabilitacionUrbana()));
        row.createCell(c++).setCellValue(nvl(x.getDescripcion()));
        row.createCell(c++).setCellValue(nvl(x.getEstadoHabilitacionUrbana()));
        row.createCell(c++).setCellValue(nvl(x.getCodigoHu_Predio()));
        row.createCell(c++).setCellValue(nvl(x.getDescripcionHu_Predio()));
        row.createCell(c++).setCellValue(nvl(x.getManzana()));
        row.createCell(c++).setCellValue(nvl(x.getLote()));
        row.createCell(c++).setCellValue(nvl(x.getNumero()));
        row.createCell(c++).setCellValue(nvl(x.getInterior()));
        row.createCell(c++).setCellValue(nvl(x.getCodhaburbmzlt()));
        row.createCell(c++).setCellValue(nvl(x.getHuvianumero()));
        row.createCell(c++).setCellValue(nvl(x.getCondicionPredio()));
        row.createCell(c++).setCellValue(nvl(x.getFechaAdquisicion()));
        row.createCell(c++).setCellValue(nvl(x.getCodigoUso()));
        row.createCell(c++).setCellValue(nvl(x.getDescripcionUso()));
        row.createCell(c++).setCellValue(nvl(x.getTipoPredio()));
        row.createCell(c++).setCellValue(nvl(x.getCondicionPropietario()));
        row.createCell(c++).setCellValue(nvl(x.getPorcentajeCondomino()));
        row.createCell(c++).setCellValue(nvl(x.getAreaTerreno()));
        row.createCell(c++).setCellValue(nvl(x.getAreaTerrenoComun()));
        row.createCell(c++).setCellValue(nvl(x.getArancel()));
        row.createCell(c++).setCellValue(nvl(x.getValorTerreno()));
        row.createCell(c++).setCellValue(nvl(x.getAreaConstruida()));
        row.createCell(c++).setCellValue(nvl(x.getAreaConstruidaComun()));
        // En tu DTO el nombre es "valorCreaConstruida" (no "valorAreaConstruida")
        row.createCell(c++).setCellValue(nvl(x.getValorCreaConstruida()));
        // En tu DTO el nombre es "valorCtrasInstalaciones"
        row.createCell(c++).setCellValue(nvl(x.getValorCtrasInstalaciones()));
        row.createCell(c++).setCellValue(nvl(x.getValorPredio()));
        row.createCell(c++).setCellValue(nvlD(x.getValor_a_comparar_areaconstrucciones()));
        row.createCell(c++).setCellValue(nvl(x.getUbicado_huvianumero()));
        row.createCell(c++).setCellValue(nvl(x.getUbicado_humanzanalote()));
        row.createCell(c++).setCellValue(x.getTotalCarga());
        row.createCell(c++).setCellValue(nvl(x.getCodigocatastral()));
        row.createCell(c++).setCellValue(nvl(x.getCodigocatastral_nuevo()));
        row.createCell(c++).setCellValue(nvl(x.getCodigo_hu_manzana_lote()));
        row.createCell(c++).setCellValue(nvl(x.getCodigo_hu_via_numero()));
        return rowIndex + 1;
    }

    private String nvl(String v) { return v == null ? "" : v; }
    private double nvlD(Double d) { return d == null ? 0.0 : d; }
}
