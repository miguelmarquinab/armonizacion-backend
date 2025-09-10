package api.ArmonizacionCatastral.Controllers;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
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
import org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody;

import api.ArmonizacionCatastral.Excepciones.BadRequest400;
import api.ArmonizacionCatastral.Model.General.ActualizaEstadoMasivo;
import api.ArmonizacionCatastral.Model.General.ActualizarRegistro;
import api.ArmonizacionCatastral.Model.General.EliminarRegistro;
import api.ArmonizacionCatastral.Model.General.FilterID;
import api.ArmonizacionCatastral.Model.InformacionProcesada.FilterRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.TipoDocumentoIdentidad.TipoDocumentoIdentidadDetalleResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.TipoDocumentoIdentidad.TipoDocumentoIdentidadRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.TipoDocumentoIdentidad.TipoDocumentoIdentidadResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.TipoVia.TipoViaRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.TipoVia.TipoViaResponse;
import api.ArmonizacionCatastral.Model.Respuesta.RespuestaApi;
import api.ArmonizacionCatastral.Service.ITipoDocumentoIdentidadService;
import api.ArmonizacionCatastral.Service.ITipoViaService;
import api.ArmonizacionCatastral.Service.TipoDocumentoIdentidadServiceImpl;
import api.ArmonizacionCatastral.Util.ReporteTipoDocumentoIdentidad;
import api.ArmonizacionCatastral.Util.ReporteTipoVia;

@RestController
@RequestMapping("/tipoDocumentoIdentidad/")
public class TipoDocumentoIdentidadControllers {

    @Autowired
    private ITipoDocumentoIdentidadService serviceDocumentoIdentidad;

    @PostMapping("listar")
    public ResponseEntity<RespuestaApi<List<TipoDocumentoIdentidadResponse>>> ListarTipoDocumentoIdentidad(@RequestBody FilterRequest filtro) {
        List<TipoDocumentoIdentidadResponse> lista = serviceDocumentoIdentidad.ListarTipoDocumentoIdentidad(filtro);
        RespuestaApi<List<TipoDocumentoIdentidadResponse>> result = new RespuestaApi<List<TipoDocumentoIdentidadResponse>>(true, "Success", lista);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PostMapping("detalle")
    public ResponseEntity<RespuestaApi<TipoDocumentoIdentidadDetalleResponse>> DetalleTipoDocumentoIdentidad(@RequestBody FilterID filtro) {
        TipoDocumentoIdentidadDetalleResponse lista = serviceDocumentoIdentidad.DetalleTipoDocumentoIdentidad(filtro);
        RespuestaApi<TipoDocumentoIdentidadDetalleResponse> result = new RespuestaApi<TipoDocumentoIdentidadDetalleResponse>(true, "Success", lista);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PostMapping("actualizar")
    public ResponseEntity<RespuestaApi> ActualizarTipoDocumentoIdentidad(@RequestBody TipoDocumentoIdentidadRequest filtro) {
        serviceDocumentoIdentidad.ActualizarTipoDocumentoIdentidad(filtro);
        RespuestaApi result = new RespuestaApi(true, "Actualización Exitosa", null);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PostMapping("eliminar")
    public ResponseEntity<RespuestaApi> EliminarTipoDocumentoIdentidad(@RequestBody EliminarRegistro filtro) {
        serviceDocumentoIdentidad.EliminarTipoDocumentoIdentidad(filtro);
        String mensaje = filtro.getEstado().equals(true) ? "Activación Exitosa" : "Eliminación Exitosa";
        RespuestaApi result = new RespuestaApi(true, mensaje, null);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PostMapping("cerrarRegistro")
    public ResponseEntity<RespuestaApi> CerrarRegistro(@RequestBody ActualizarRegistro filtro) {
        serviceDocumentoIdentidad.ActualizarEstadoRegistro(filtro);
        RespuestaApi result = new RespuestaApi(true, "Registro Cerrado", null);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PostMapping("actualizarRegistroMasivo")
    public ResponseEntity<RespuestaApi> CerrarRegistroMasivo(@RequestBody ActualizaEstadoMasivo filtro) {
        serviceDocumentoIdentidad.ActualizarEstadoRegistroMasivo(filtro);
        RespuestaApi result = new RespuestaApi(true, "Registro Cerrado", null);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @RequestMapping(value = "/excel", method = RequestMethod.GET)
    public ResponseEntity<StreamingResponseBody> obtenerListaReporteAC(@RequestParam Integer idCarga,
            @RequestParam Integer idTipoValidacion,
            @RequestParam String estadoProceso) throws IOException, SQLException {

        Integer pagina = 1;
        Integer cantidadAcumulada = 1;
        Integer cantidadObtenida = 0;
        Integer tamanioPagina = 5000;
        File currDir = new File(".");
        String path = currDir.getAbsolutePath();

        DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd_HH_mm_ss");
        String nombreArchivo = "tipoDocumentoIdentidad_" + dateFormatter.format(new Date()) + ".xlsx";

        String servidor = System.getProperty("os.name");
        String rutaArchivo = "";
        if (servidor != null && servidor.contains("Windows")) {
            System.out.println("ENTRO A Windows");
            rutaArchivo = "C:\\ExportacionExcel" + File.separator + nombreArchivo;
        } else {
            System.out.println("ENTRO A LINUX");
            rutaArchivo = "/home/webserver/tmp" + File.separator + nombreArchivo;
        }

        ReporteTipoDocumentoIdentidad exporter = null;
        FilterRequest filtro = new FilterRequest();
        filtro.setEstadoProceso(estadoProceso);
        filtro.setIdCarga(idCarga);
        filtro.setIdTipoValidacion(idTipoValidacion);

        do {
            filtro.setNumeroPagina(pagina);
            filtro.setTamanioPagina(tamanioPagina);

            List<TipoDocumentoIdentidadResponse> lista = serviceDocumentoIdentidad.ListarTipoDocumentoIdentidad(filtro);
            cantidadObtenida = lista == null ? 0 : lista.size();

            if (pagina == 1) {
                if (cantidadObtenida == null || cantidadObtenida < 1) {
                    throw new BadRequest400("No Existe información para generar el Excel");
                }

                exporter = new ReporteTipoDocumentoIdentidad(rutaArchivo);
            }

            cantidadAcumulada = exporter.AgregarRegistros(lista, cantidadAcumulada);
            lista.clear();
            pagina++;
        } while (cantidadObtenida > 0 && tamanioPagina.equals(cantidadObtenida));

        exporter.FinalizarExcel();

        File file = new File(rutaArchivo);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"));
        headers.setContentDispositionFormData("attachment", nombreArchivo);
        headers.setContentLength(file.length());

        StreamingResponseBody responseBody = outputStream -> {
            try (InputStream inputStream = new FileInputStream(file)) {
                byte[] buffer = new byte[4096];
                int bytesRead;
                while ((bytesRead = inputStream.read(buffer)) != -1) {
                    outputStream.write(buffer, 0, bytesRead);
                }
            } catch (IOException e) {
                file.delete();
            } finally {
                file.delete();
            }
        };
        return new ResponseEntity<>(responseBody, headers, HttpStatus.OK);
    }
}
