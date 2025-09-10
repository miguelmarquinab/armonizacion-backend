package api.ArmonizacionCatastral.Controllers;

import api.ArmonizacionCatastral.Util.EstructuraExcel;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Date;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/estructura/")
public class EstructurasExcelController {

    @RequestMapping(value = "/excel", method = RequestMethod.GET)
    public ResponseEntity<byte[]> obtenerListaReporteAC(@RequestParam("idTipoCarga") String idTipoCarga) throws IOException {

        SXSSFWorkbook workbook = new SXSSFWorkbook();
        SXSSFSheet sheet = workbook.createSheet("Estructura");

      
        File currDir = new File(".");
        String path = currDir.getAbsolutePath();

        DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd_HH_mm_ss");
        String nombreArchivo = "Estructura_" + dateFormatter.format(new Date()) + ".xlsx";

        String servidor = System.getProperty("os.name");
        String rutaArchivo = "";
        if (servidor != null && servidor.contains("Windows")) {
            System.out.println("ENTRO A Windows");
            rutaArchivo = "C:\\ExportacionExcel" + File.separator + nombreArchivo;
        } else {
            System.out.println("ENTRO A LINUX");
            rutaArchivo = "/home/webserver/tmp" + File.separator + nombreArchivo;
        }

        EstructuraExcel exporter = null;
        exporter = new EstructuraExcel(rutaArchivo, idTipoCarga);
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
