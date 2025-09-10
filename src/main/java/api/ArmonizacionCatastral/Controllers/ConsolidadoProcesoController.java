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
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;

@RestController
@RequestMapping("/reporteProceso")
public class ConsolidadoProcesoController {

    @Autowired
    private IProcesarInformacionService service;

    @RequestMapping(value = "/consolidadoExcel", method = RequestMethod.GET)
    public ResponseEntity<byte[]> obtenerListaReporteAC(@RequestParam Integer idCarga
    ) throws IOException, SQLException {

        SXSSFWorkbook workbook = new SXSSFWorkbook();
        SXSSFSheet sheet = workbook.createSheet("ReporteConsolidado");

        Integer pagina = 1;
        Integer cantidadAcumulada = 1;
        Integer cantidadObtenida = 0;
        Integer tamanioPagina = 4000;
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
        ReporteConsolidadoProceso exporter = null;

        do {
            System.out.println("PAGINA: " + pagina);
            List<ConsolidadoProcesoRequest> lista = service.ListarConsolidadoProceso(idCarga, pagina, tamanioPagina);
            cantidadObtenida = lista == null ? 0 : lista.size();
            System.out.println("LA LISTA DE VIA: " + lista.size());
            if (pagina == 1) {
                if (cantidadObtenida == null || cantidadObtenida < 1) {
                    throw new BadRequest400("No Existe información para generar el Excel");
                }

                exporter = new ReporteConsolidadoProceso(rutaArchivo);
            }

            cantidadAcumulada = exporter.AgregarRegistros(lista, cantidadAcumulada);
            lista.clear();
            pagina++;
        } while (cantidadObtenida > 0 && tamanioPagina.equals(cantidadObtenida));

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
        System.out.println("LEGO  1 " + lista.size());
        List<ConsolidadoTotalRegistrosEstado> listaEstado = service.ListarConsolidadoEstado(idCarga);
        System.out.println("LEGO  2 " + listaEstado.size());
        List<ConsolidadoTotalRegistrosInconsistencias> listaInconsistencias = service.ListarConsolidadoInconsistencias(idCarga);
        System.out.println("LEGO  3 " + listaInconsistencias.size());
        exporter.AgregarRegistrosPrincipal(lista, "CONSOLIDADO REGISTROS", 1);
        System.out.println("LEGO  4 "   );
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