package api.ArmonizacionCatastral.Controllers;

import java.io.File;
import java.io.IOException;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import api.ArmonizacionCatastral.Excepciones.BadRequest400;
import api.ArmonizacionCatastral.Model.General.ActualizaEstadoMasivo;
import api.ArmonizacionCatastral.Model.General.ActualizarRegistro;
import api.ArmonizacionCatastral.Model.General.EliminarRegistro;
import api.ArmonizacionCatastral.Model.General.FilterID;
import api.ArmonizacionCatastral.Model.InformacionProcesada.FilterRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.Via.ViaDetalleResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.Via.ViaRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.Via.ViaResponse;
import api.ArmonizacionCatastral.Model.Respuesta.RespuestaApi;
import api.ArmonizacionCatastral.Service.IViaService;
import api.ArmonizacionCatastral.Util.ReporteVia;
import java.nio.file.Files;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;

@RestController
@RequestMapping("/via/")
public class ViaControllers {

    @Autowired
    private IViaService serviceVia;

    @PostMapping("listar")
    public ResponseEntity<RespuestaApi<List<ViaResponse>>> ListarVia(@RequestBody FilterRequest filtro) {
        List<ViaResponse> lista = serviceVia.ListarVia(filtro);
        RespuestaApi<List<ViaResponse>> result = new RespuestaApi<List<ViaResponse>>(true, "Success", lista);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PostMapping("detalle")
    public ResponseEntity<RespuestaApi<ViaDetalleResponse>> DetalleVia(@RequestBody FilterID filtro) {
        ViaDetalleResponse lista = serviceVia.DetalleVia(filtro);
        RespuestaApi<ViaDetalleResponse> result = new RespuestaApi<ViaDetalleResponse>(true, "Success", lista);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PostMapping("actualizar")
    public ResponseEntity<RespuestaApi> ActualizarVia(@RequestBody ViaRequest filtro) {
        serviceVia.ActualizarVia(filtro);
        RespuestaApi result = new RespuestaApi(true, "Actualización Exitosa", null);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PostMapping("registrar")
    public ResponseEntity<RespuestaApi> RegistrarVia(@RequestBody ViaRequest filtro) {
        serviceVia.RegistrarVia(filtro);
        RespuestaApi result = new RespuestaApi(true, "Actualización Exitosa", null);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PostMapping("eliminar")
    public ResponseEntity<RespuestaApi> EliminarVia(@RequestBody EliminarRegistro filtro) {
        serviceVia.EliminarVia(filtro);
        String mensaje = filtro.getEstado().equals(true) ? "Activación Exitosa" : "Eliminación Exitosa";

        RespuestaApi result = new RespuestaApi(true, mensaje, null);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PostMapping("cerrarRegistro")
    public ResponseEntity<RespuestaApi> CerrarRegistro(@RequestBody ActualizarRegistro filtro) {
        serviceVia.ActualizarEstadoRegistro(filtro);
        RespuestaApi result = new RespuestaApi(true, "Registro Cerrado", null);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PostMapping("actualizarRegistroMasivo")
    public ResponseEntity<RespuestaApi> CerrarRegistroMasivo(@RequestBody ActualizaEstadoMasivo filtro) {
        serviceVia.ActualizarEstadoRegistroMasivo(filtro);
        RespuestaApi result = new RespuestaApi(true, "Registro Cerrado", null);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @RequestMapping(value = "/excel", method = RequestMethod.GET)
    public ResponseEntity<byte[]> obtenerListaReporteAC(@RequestParam Integer idCarga,
            @RequestParam Integer idTipoValidacion,
            @RequestParam String estadoProceso,
            @RequestParam(name = "valorBusqueda", required = false) String valorBusqueda,
            @RequestParam(name = "filtroBusqueda", required = false) String filtroBusqueda,
            @RequestParam(name = "usuarioAsignacion", required = false) String usuarioAsignacion
    ) throws IOException, SQLException {

        SXSSFWorkbook workbook = new SXSSFWorkbook();
        SXSSFSheet sheet = workbook.createSheet("ReporteVia");

        Integer pagina = 1;
        Integer cantidadAcumulada = 1;
        Integer cantidadObtenida = 0;
        Integer tamanioPagina = 5000;
        File currDir = new File(".");
        String path = currDir.getAbsolutePath();

        DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd_HH_mm_ss");
        String nombreArchivo = "Via_" + dateFormatter.format(new Date()) + ".xlsx";

        String servidor = System.getProperty("os.name");
        String rutaArchivo = "";
        if (servidor != null && servidor.contains("Windows")) {
            System.out.println("ENTRO A Windows");
            rutaArchivo = "C:\\ExportacionExcel" + File.separator + nombreArchivo;
        } else {
            System.out.println("ENTRO A LINUX");
            rutaArchivo = "/home/webserver/tmp" + File.separator + nombreArchivo;
        }

        ReporteVia exporter = null;
        FilterRequest filtro = new FilterRequest();
        filtro.setEstadoProceso(estadoProceso);
        filtro.setIdCarga(idCarga);
        filtro.setIdTipoValidacion(idTipoValidacion);
        filtro.setValorBusqueda(valorBusqueda == null ? "" : valorBusqueda);
        filtro.setUsuarioAsignacion(usuarioAsignacion == null ? "" : usuarioAsignacion);
        filtro.setFiltroBusqueda(filtroBusqueda);

        do {
            filtro.setNumeroPagina(pagina);
            filtro.setTamanioPagina(tamanioPagina);
            System.out.println("PAGINA: " + pagina);
            List<ViaResponse> lista = serviceVia.ListarVia(filtro);
            cantidadObtenida = lista == null ? 0 : lista.size();
            System.out.println("LA LISTA DE VIA: " + lista.size());
            if (pagina == 1) {
                if (cantidadObtenida == null || cantidadObtenida < 1) {
                    throw new BadRequest400("No Existe información para generar el Excel");
                }

                exporter = new ReporteVia(rutaArchivo);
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

    @PostMapping("historico")
    public ResponseEntity<RespuestaApi> HistoricoVia(@RequestBody FilterID filtro) {
        List<ViaDetalleResponse> lista = serviceVia.HistoricoVia(filtro);
        RespuestaApi result = new RespuestaApi(true, "Success", lista);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

}
