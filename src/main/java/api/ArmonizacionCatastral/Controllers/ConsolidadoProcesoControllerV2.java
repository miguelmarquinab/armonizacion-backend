package api.ArmonizacionCatastral.Controllers;

import api.ArmonizacionCatastral.Excepciones.BadRequest400;
import api.ArmonizacionCatastral.Model.InformacionProcesada.ConsolidadoProcesoRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.ConsolidadoTotalRegistros;
import api.ArmonizacionCatastral.Model.InformacionProcesada.ConsolidadoTotalRegistrosEstado;
import api.ArmonizacionCatastral.Model.InformacionProcesada.ConsolidadoTotalRegistrosInconsistencias;
import api.ArmonizacionCatastral.Service.IProcesarInformacionService;
import api.ArmonizacionCatastral.Util.ReporteConsolidadoProceso;
import api.ArmonizacionCatastral.Util.ReporteConsolidadoProcesoInconsistencia;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import api.ArmonizacionCatastral.Util.ReporteConsolidadoProcesoV2;

import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody;

@RestController
@RequestMapping("/reporteProceso")

public class ConsolidadoProcesoControllerV2 {

    @Autowired
    private IProcesarInformacionService service;

    // Límite de filas por hoja XLSX (índice máximo = 1_048_575)
    private static final int XLSX_MAX_LAST_ROW_INDEX = 4_048_575;

    // =========================================
    // NUEVO: Endpoint streaming (sin archivos)
    // =========================================
    @RequestMapping(value = "/consolidadoExcel", method = RequestMethod.GET)
    public ResponseEntity<StreamingResponseBody> consolidadoExcel(@RequestParam Integer idCarga)
            throws IOException, SQLException {

        DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd_HH_mm_ss");
        String nombreArchivo = "Consolidado_" + dateFormatter.format(new Date()) + ".xlsx";

        StreamingResponseBody body = out -> {
            // ventana pequeña para limitar RAM; SXSSF usa temporales internos
            SXSSFWorkbook workbook = new SXSSFWorkbook(100);
            try {
                int pagina = 1;
                int tamanioPagina = 4000;

                int hojaNum = 1;
                SXSSFSheet sheet = workbook.createSheet("Consolidado " + hojaNum);
                int rowIndex = 0;

                // tu utilidad ya adaptada a SXSSFSheet
                ReporteConsolidadoProcesoV2 exporter = new ReporteConsolidadoProcesoV2(sheet);
                rowIndex = exporter.escribirCabecera(rowIndex);

                while (true) {
                    List<ConsolidadoProcesoRequest> lista =
                            service.ListarConsolidadoProceso(idCarga, pagina, tamanioPagina);

                    int n = (lista == null) ? 0 : lista.size();
                    if (pagina == 1 && n < 1) {
                        throw new BadRequest400("No Existe información para generar el Excel");
                    }

                    for (ConsolidadoProcesoRequest item : lista) {
                        if (rowIndex >= XLSX_MAX_LAST_ROW_INDEX) {
                            // Nuevo sheet al alcanzar el tope de filas
                            hojaNum++;
                            sheet = workbook.createSheet("Consolidado " + hojaNum);
                            exporter = new ReporteConsolidadoProcesoV2(sheet);
                            rowIndex = exporter.escribirCabecera(0);
                        }
                        rowIndex = exporter.escribirFila(item, rowIndex);
                    }

                    if (n < tamanioPagina) break; // última página
                    pagina++;
                }

                // Escribe el XLSX directamente al socket del cliente
                workbook.write(out);
            } finally {
                try { workbook.dispose(); } catch (Exception ignore) {}
                try { workbook.close(); }   catch (Exception ignore) {}
            }
        };

        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=" + nombreArchivo)
                .contentType(MediaType.parseMediaType(
                        "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(body);
    }

    // =========================================
    // TAL CUAL ESTABA (aún basado en archivo)
    // Si quieres, luego lo migramos a streaming igual.
    // =========================================
    @RequestMapping(value = "/consolidadoInconsistenciaExcel", method = RequestMethod.GET)
    public ResponseEntity<byte[]> obtenerReporteProceso(@RequestParam Integer idCarga
    ) throws IOException, SQLException {
        File currDir = new File(".");
        String path = currDir.getAbsolutePath();

        DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd_HH_mm_ss");
        String nombreArchivo = "Consolidado_" + dateFormatter.format(new Date()) + ".xlsx";

        String servidor = System.getProperty("os.name");
        String rutaArchivo = "";
        if (servidor != null && servidor.contains("Windows")) {
            System.out.println("ENTRO A Windows");
            rutaArchivo = "C:\\ExportacionExcel" + File.separator + nombreArchivo;
        } else {
            System.out.println("ENTRO A LINUX");
            rutaArchivo = "/home/webserver/tmp" + File.separator + nombreArchivo;
        }
        ReporteConsolidadoProcesoInconsistencia exporter = null;
        exporter = new ReporteConsolidadoProcesoInconsistencia(rutaArchivo);

        List<ConsolidadoTotalRegistros> lista = service.ListarConsolidadoTotal(idCarga);
        //System.out.println("LEGO  1 " + lista.size());
        List<ConsolidadoTotalRegistrosEstado> listaEstado = service.ListarConsolidadoEstado(idCarga);
        //System.out.println("LEGO  2 " + listaEstado.size());
        List<ConsolidadoTotalRegistrosInconsistencias> listaInconsistencias = service.ListarConsolidadoInconsistencias(idCarga);
        //System.out.println("LEGO  3 " + listaInconsistencias.size());
        exporter.AgregarRegistrosPrincipal(lista, "CONSOLIDADO REGISTROS", 1);
        //System.out.println("LEGO  4 ");
        exporter.AgregarRegistrosEstados(listaEstado, "CONSOLIDADO REGISTROS - ESTADOS", 2);
        exporter.AgregarRegistrosInconsistencias(listaInconsistencias, "CONSOLIDADO REGISTROS - INCONSISTENCIAS ", 3);

        exporter.FinalizarExcel();

        // BUSCA EL ARCHIVO GENERADO
        File file = new File(rutaArchivo);
        byte[] bytes = Files.readAllBytes(file.toPath());
        file.delete();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        headers.setContentDispositionFormData("attachment", nombreArchivo);
        headers.setContentLength(bytes.length);

        return new ResponseEntity<>(bytes, headers, HttpStatus.OK);
    }
}
