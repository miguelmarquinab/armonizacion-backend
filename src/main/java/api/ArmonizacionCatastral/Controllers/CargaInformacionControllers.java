package api.ArmonizacionCatastral.Controllers;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import org.dhatim.fastexcel.reader.ReadableWorkbook;
import org.dhatim.fastexcel.reader.Row;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.google.gson.Gson;
import api.ArmonizacionCatastral.Excepciones.BadRequest400;
import api.ArmonizacionCatastral.Herramienta.RespuestaGeneral;
import api.ArmonizacionCatastral.Model.CargaInformacion.CargaInformacion;
import api.ArmonizacionCatastral.Model.CargaInformacion.CargaInformacionFilter;
import api.ArmonizacionCatastral.Model.CargaInformacion.ConstruccionRequest;
import api.ArmonizacionCatastral.Model.CargaInformacion.ContribuyenteRequest;
import api.ArmonizacionCatastral.Model.CargaInformacion.HabilitacionUrbanaRequest;
import api.ArmonizacionCatastral.Model.CargaInformacion.PredioUrbanoRequest;
import api.ArmonizacionCatastral.Model.CargaInformacion.ViaRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.ObrasComplementarias.ObraComplementaria;
import api.ArmonizacionCatastral.Model.InformacionProcesada.ObrasComplementarias.ObraComplementariaMaestro;
import api.ArmonizacionCatastral.Model.ProcesarInformacion.ProcesoInformacionRequest;
import api.ArmonizacionCatastral.Model.Respuesta.RespuestaApi;
import api.ArmonizacionCatastral.Service.ICargaInformacionService;
import api.ArmonizacionCatastral.Service.IProcesarInformacionService;
import java.util.Iterator;
import java.util.Optional;
import org.dhatim.fastexcel.reader.Sheet;

@RestController
@RequestMapping("/cargaInformacion/")
public class CargaInformacionControllers {

    @Autowired
    private ICargaInformacionService cargaInformacionService;

    @Autowired
    private RespuestaGeneral respuestaGeneral;

    @Autowired
    private IProcesarInformacionService service;

    @PostMapping("importarArchivo")
    public ResponseEntity<RespuestaApi> cargarArchivo(@RequestParam("idDistrito") int idDistrito,
            @RequestParam("idCarga") int idCarga, @RequestParam("idTipoCarga") String idTipoCarga,
            @RequestParam("comentario") String comentario, @RequestParam("usuarioRegistro") String usuarioRegistro,
            @RequestParam("archivoExcel") MultipartFile file) throws IOException {

        String mensaje = cargaInformacionService.VerificarCarga(idDistrito, idCarga, idTipoCarga);

        //if (mensaje != null) {
        //    return respuestaGeneral.Error_400("Existe una carga para este Distrito");
        //}
        if (idTipoCarga.equals("0001")) {

            List<ViaRequest> batchLista = new ArrayList<>();

            final Integer IDCarga = cargaInformacionService.ObtenerIDCarga(idCarga, idDistrito, comentario, usuarioRegistro);

            try (ReadableWorkbook wb = new ReadableWorkbook(file.getInputStream())) {
                wb.getSheets().forEach(sheet -> {

                    /* try (Stream<Row> rows = sheet.openStream()) {
                        Iterator<Row> iterator = rows.iterator();
                        // Skip the first 7 rows
                        for (int i = 0; i < 7 && iterator.hasNext(); i++) {
                            iterator.next();
                        }

                        // Process the remaining rows and break when needed
                        while (iterator.hasNext()) {
                            Row row = iterator.next();
                            String tipoVia = row.getCellAsString(0).orElse("NO_ENCONTRADO");
                            System.out.println(tipoVia);
                            if(!tipoVia.equals("Código de Via")){
                                 throw new BadRequest400("Las Cabeceras deben de Ser iguales a la Plantilla");
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }*/
                    try (Stream<Row> rows = sheet.openStream()) {
                        rows.skip(8).forEach(r -> {

                            ViaRequest registro = new ViaRequest();

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(0).orElseThrow();
                                registro.setCodigoVia(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setCodigoVia(r.getCellAsString(0).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(1).orElseThrow();
                                registro.setNombreVia(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setNombreVia(r.getCellAsString(1).orElse(null));
                            }
                            try {
                                BigDecimal numericValue = r.getCellAsNumber(2).orElseThrow();
                                registro.setTipoVia(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setTipoVia(r.getCellAsString(2).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(3).orElseThrow();
                                registro.setCuadra(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setCuadra(r.getCellAsString(3).orElse(null));
                            }
                            try {
                                BigDecimal numericValue = r.getCellAsNumber(4).orElseThrow();
                                registro.setLado(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setLado(r.getCellAsString(4).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(5).orElseThrow();
                                registro.setSector(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setSector(r.getCellAsString(5).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(6).orElseThrow();
                                registro.setManzana(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setManzana(r.getCellAsString(6).orElse(null));
                            }

                            registro.setOrigen("D");
                            batchLista.add(registro);

                            if (batchLista != null && batchLista.size() >= 1000) {
                                Gson gson = new Gson();
                                String listaJson = gson.toJson(batchLista);
                                batchLista.clear();
                                cargaInformacionService.cargarArchivo(IDCarga, idDistrito, idTipoCarga, comentario, usuarioRegistro, listaJson);
                                listaJson = null;
                            }
                        });

                        if (batchLista != null && batchLista.size() > 0) {
                            Gson gson = new Gson();
                            String listaJson = gson.toJson(batchLista);
                            batchLista.clear();
                            cargaInformacionService.cargarArchivo(IDCarga, idDistrito, idTipoCarga, comentario, usuarioRegistro, listaJson);
                            listaJson = null;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                });
            }
        } else if (idTipoCarga.equals("0005")) {
            List<ViaRequest> batchLista = new ArrayList<>();
            final Integer IDCarga = cargaInformacionService.ObtenerIDCarga(idCarga, idDistrito, comentario, usuarioRegistro);
            try (ReadableWorkbook wb = new ReadableWorkbook(file.getInputStream())) {
                wb.getSheets().forEach(sheet -> {
                    try (Stream<Row> rows = sheet.openStream()) {

                        rows.skip(8).forEach(r -> {

                            ViaRequest registro = new ViaRequest();
                            try {
                                BigDecimal numericValue = r.getCellAsNumber(0).orElseThrow();
                                registro.setCodigoVia(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setCodigoVia(r.getCellAsString(0).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(1).orElseThrow();
                                registro.setCodigoHabilitacionUrbana(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setCodigoHabilitacionUrbana(r.getCellAsString(1).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(2).orElseThrow();
                                registro.setCodigoViaDistrito(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setCodigoViaDistrito(r.getCellAsString(2).orElse(null));
                            }

                            registro.setTipoVia(r.getCellAsString(3).orElse(null));

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(4).orElseThrow();
                                registro.setNombreVia(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setNombreVia(r.getCellAsString(4).orElse(null));
                            }

                            //  try {
                            //      BigDecimal numericValue = r.getCellAsNumber(5).orElseThrow();
                            //      registro.setSector(String.valueOf(numericValue));
                            //   } catch (Exception e) {
                            //       registro.setSector(r.getCellAsString(5).orElse(null));
                            //  }
                            try {
                                BigDecimal numericValue = r.getCellAsNumber(5).orElseThrow();
                                registro.setCodigoHabilitacionUrbanaBG(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setCodigoHabilitacionUrbanaBG(r.getCellAsString(5).orElse(null));
                            }

                            registro.setOrigen("A");

                            batchLista.add(registro);

                            if (batchLista != null && batchLista.size() >= 1000) {
                                Gson gson = new Gson();
                                String listaJson = gson.toJson(batchLista);
                                batchLista.clear();
                                cargaInformacionService.cargarArchivo(IDCarga, idDistrito, idTipoCarga, comentario, usuarioRegistro, listaJson);
                                listaJson = null;
                            }

                        });

                        if (batchLista != null && batchLista.size() > 0) {
                            Gson gson = new Gson();
                            String listaJson = gson.toJson(batchLista);
                            batchLista.clear();
                            cargaInformacionService.cargarArchivo(IDCarga, idDistrito, idTipoCarga, comentario, usuarioRegistro, listaJson);
                            listaJson = null;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                });
            }
        } else if (idTipoCarga.equals("0002")) {
            List<ContribuyenteRequest> batchLista = new ArrayList<>();
            final Integer IDCarga = cargaInformacionService.ObtenerIDCarga(idCarga, idDistrito, comentario, usuarioRegistro);
            try (ReadableWorkbook wb = new ReadableWorkbook(file.getInputStream())) {
                wb.getSheets().forEach(sheet -> {
                    try (Stream<Row> rows = sheet.openStream()) {

                        rows.skip(8).forEach(r -> {

                            ContribuyenteRequest registro = new ContribuyenteRequest();
                            try {
                                BigDecimal numericValue = r.getCellAsNumber(0).orElseThrow();
                                registro.setCodigoContribuyente(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setCodigoContribuyente(r.getCellAsString(0).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(1).orElseThrow();
                                registro.setApellidoPaterno(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setApellidoPaterno(r.getCellAsString(1).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(2).orElseThrow();
                                registro.setApellidoMaterno(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setApellidoMaterno(r.getCellAsString(2).orElse(null));
                            }
                            System.out.println("" + registro.getCodigoContribuyente());

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(3).orElseThrow();
                                registro.setNombres(String.valueOf(numericValue));
                            } catch (Exception e) {
                                try {
                                    registro.setNombres(r.getCellAsString(3).orElse(null));
                                } catch (Exception t) {
                                    registro.setNombres(null);
                                }
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(4).orElseThrow();
                                registro.setRazonSocial(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setRazonSocial(r.getCellAsString(4).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(5).orElseThrow();
                                registro.setTipoDocumento(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setTipoDocumento(r.getCellAsString(5).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(6).orElseThrow();
                                registro.setNumeroDocumento(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setNumeroDocumento(r.getCellAsString(6).orElse(null));
                            }

                            try {
                                registro.setDomicilioFiscal(r.getCellAsString(7).orElse(null));
                            } catch (Exception e) {
                                System.out.println("CAYO EN EL ID DEL CONTRIBUYENTE: " + registro.getCodigoContribuyente());
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(8).orElseThrow();
                                registro.setGenero(String.valueOf(numericValue));

                            } catch (Exception e) {
                                registro.setGenero(r.getCellAsString(8).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(9).orElseThrow();
                                registro.setTelefono(String.valueOf(numericValue));

                            } catch (Exception e) {
                                registro.setTelefono(r.getCellAsString(9).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(10).orElseThrow();
                                registro.setCorreo(String.valueOf(numericValue));

                            } catch (Exception e) {
                                try {
                                    registro.setCorreo(r.getCellAsString(10).orElse(null));
                                } catch (Exception ex) {
                                    registro.setCorreo("");
                                }
                            }

                            batchLista.add(registro);

                            if (batchLista != null && batchLista.size() >= 1000) {
                                Gson gson = new Gson();
                                String listaJson = gson.toJson(batchLista);
                                batchLista.clear();
                                cargaInformacionService.cargarArchivo(IDCarga, idDistrito, idTipoCarga, comentario, usuarioRegistro, listaJson);

                                listaJson = null;
                            }

                        });

                        if (batchLista != null && batchLista.size() > 0) {
                            Gson gson = new Gson();
                            String listaJson = gson.toJson(batchLista);
                            batchLista.clear();
                            cargaInformacionService.cargarArchivo(IDCarga, idDistrito, idTipoCarga, comentario, usuarioRegistro, listaJson);
                            listaJson = null;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                });
            }

        } else if (idTipoCarga.equals("0003")) {
            List<PredioUrbanoRequest> batchLista = new ArrayList<>();
            final Integer IDCarga = cargaInformacionService.ObtenerIDCarga(idCarga, idDistrito, comentario, usuarioRegistro);
            try (ReadableWorkbook wb = new ReadableWorkbook(file.getInputStream())) {
                wb.getSheets().forEach(sheet -> {
                    try (Stream<Row> rows = sheet.openStream()) {

                        rows.skip(8).forEach(r -> {
                            PredioUrbanoRequest registro = new PredioUrbanoRequest();
                            try {
                                BigDecimal numericValue = r.getCellAsNumber(0).orElseThrow();
                                registro.setCodigoContribuyente(String.valueOf(numericValue));
                            } catch (Exception e) {
                                try {
                                    registro.setCodigoContribuyente(r.getCellAsString(0).orElse(null));
                                } catch (Exception ex) {
                                    registro.setCodigoContribuyente(null);
                                }

                            }
                            System.out.println(registro.getCodigoContribuyente());
                            try {
                                BigDecimal numericValue = r.getCellAsNumber(1).orElseThrow();
                                registro.setCodigoPredio(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setCodigoPredio(r.getCellAsString(1).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(2).orElseThrow();
                                registro.setCodigoVia(String.valueOf(numericValue));
                            } catch (Exception e) {
                                System.out.println("" + registro.getCodigoPredio());
                                System.out.println("" + registro.getCodigoContribuyente());
                                registro.setCodigoVia(r.getCellAsString(2).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(3).orElseThrow();
                                registro.setTipovia(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setTipovia(r.getCellAsString(3).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(4).orElseThrow();
                                registro.setNombreVia(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setNombreVia(r.getCellAsString(4).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(5).orElseThrow();
                                registro.setNumero(String.valueOf(numericValue));
                            } catch (Exception e) {
                                try {
                                    registro.setNumero(r.getCellAsString(5).orElse(null));
                                } catch (Exception e2) {
                                    registro.setNumero("");
                                }
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(6).orElseThrow();
                                registro.setInterior(String.valueOf(numericValue));
                            } catch (Exception e) {
                                try {
                                    registro.setInterior(r.getCellAsString(6).orElse(null));
                                } catch (Exception e2) {
                                    registro.setInterior("");
                                }
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(7).orElseThrow();
                                registro.setManzana(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setManzana(r.getCellAsString(7).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(8).orElseThrow();
                                registro.setLote(String.valueOf(numericValue));
                            } catch (Exception e) {
                                try {
                                    registro.setLote(r.getCellAsString(8).orElse(null));
                                } catch (Exception ex) {
                                    registro.setLote("");
                                }
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(9).orElseThrow();
                                registro.setCodigoHabilitacionUrbana(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setCodigoHabilitacionUrbana(r.getCellAsString(9).orElse(null));
                            }

                            registro.setTipoHabilitacionUrbana(r.getCellAsString(10).orElse(null));
                            registro.setDescripcionHabilitacionUrbana(r.getCellAsString(11).orElse(null));
                            registro.setCondicionPredio(r.getCellAsString(12).orElse(null));
                            try {
                                LocalDateTime date = r.getCellAsDate(13).orElseThrow();
                                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                                String formattedDate = date.format(formatter);
                                registro.setFechaAdquisicion(formattedDate);

                            } catch (Exception e) {
                                registro.setFechaAdquisicion(r.getCellAsString(13).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(14).orElseThrow();
                                registro.setCodigoUso(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setCodigoUso(r.getCellAsString(14).orElse(null));
                            }

                            registro.setDescripcionUso(r.getCellAsString(15).orElse(null));

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(16).orElseThrow();
                                registro.setTipoPredio(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setTipoPredio(r.getCellAsString(16).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(17).orElseThrow();
                                registro.setCondicionPropietario(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setCondicionPropietario(r.getCellAsString(17).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(18).orElseThrow();
                                registro.setPorcentajeCondomino(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setPorcentajeCondomino(r.getCellAsString(18).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(19).orElseThrow();
                                registro.setAreaTerreno(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setAreaTerreno(r.getCellAsString(19).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(20).orElseThrow();
                                registro.setAreaTerrenoComun(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setAreaTerrenoComun(r.getCellAsString(20).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(21).orElseThrow();
                                registro.setArancel(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setArancel(r.getCellAsString(21).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(22).orElseThrow();
                                registro.setValorTerreno(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setValorTerreno(r.getCellAsString(22).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(23).orElseThrow();
                                registro.setAreaConstruida(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setAreaConstruida(r.getCellAsString(23).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(24).orElseThrow();
                                registro.setAreaConstruidaComun(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setAreaConstruidaComun(r.getCellAsString(24).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(25).orElseThrow();
                                registro.setValorAreaConstruida(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setValorAreaConstruida(r.getCellAsString(25).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(26).orElseThrow();
                                registro.setValorOtrasInstalaciones(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setValorOtrasInstalaciones(r.getCellAsString(26).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(27).orElseThrow();
                                registro.setValorPredio(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setValorPredio(r.getCellAsString(27).orElse(null));
                            }

                            registro.setTipoInterior(r.getCellAsString(10).orElse(null));

                            batchLista.add(registro);

                            if (batchLista != null && batchLista.size() >= 1000) {
                                Gson gson = new Gson();
                                String listaJson = gson.toJson(batchLista);
                                batchLista.clear();
                                cargaInformacionService.cargarArchivo(IDCarga, idDistrito, idTipoCarga, comentario, usuarioRegistro, listaJson);

                                listaJson = null;
                            }

                        });

                        if (batchLista != null && batchLista.size() > 0) {
                            Gson gson = new Gson();
                            String listaJson = gson.toJson(batchLista);
                            batchLista.clear();
                            cargaInformacionService.cargarArchivo(IDCarga, idDistrito, idTipoCarga, comentario, usuarioRegistro, listaJson);
                            listaJson = null;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                });
            }
        } else if (idTipoCarga.equals("0004")) {
            List<ConstruccionRequest> batchLista = new ArrayList<>();
            final Integer IDCarga = cargaInformacionService.ObtenerIDCarga(idCarga, idDistrito, comentario, usuarioRegistro);
            try (ReadableWorkbook wb = new ReadableWorkbook(file.getInputStream())) {
                wb.getSheets().forEach(sheet -> {
                    try (Stream<Row> rows = sheet.openStream()) {

                        rows.skip(8).forEach(r -> {
                            ConstruccionRequest registro = new ConstruccionRequest();
                            try {
                                BigDecimal numericValue = r.getCellAsNumber(0).orElseThrow();
                                registro.setCodigoContribuyente(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setCodigoContribuyente(r.getCellAsString(0).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(1).orElseThrow();
                                registro.setCodigoPredio(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setCodigoPredio(r.getCellAsString(1).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(2).orElseThrow();
                                registro.setNivel(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setNivel(r.getCellAsString(2).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(3).orElseThrow();
                                registro.setAnioConstruccion(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setAnioConstruccion(r.getCellAsString(3).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(4).orElseThrow();
                                registro.setClasificacion(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setClasificacion(r.getCellAsString(4).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(5).orElseThrow();
                                registro.setMaterialPredominante(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setMaterialPredominante(r.getCellAsString(5).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(6).orElseThrow();
                                registro.setEstadoConservacion(String.valueOf(numericValue));
                            } catch (Exception e) {
                                try {
                                    registro.setEstadoConservacion(r.getCellAsString(6).orElse(null));
                                } catch (Exception ex) {
                                    registro.setEstadoConservacion("");
                                }

                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(7).orElseThrow();
                                registro.setMurosColumnas(String.valueOf(numericValue));
                            } catch (Exception e) {
                                try {
                                    registro.setMurosColumnas(r.getCellAsString(7).orElse(null));
                                } catch (Exception ex) {
                                    registro.setMurosColumnas("");
                                }
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(8).orElseThrow();
                                registro.setTechos(String.valueOf(numericValue));
                            } catch (Exception e) {
                                try {
                                    registro.setTechos(r.getCellAsString(8).orElse(null));
                                } catch (Exception ex) {
                                    registro.setTechos("");
                                }
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(9).orElseThrow();
                                registro.setPisos(String.valueOf(numericValue));
                            } catch (Exception e) {
                                try {
                                    registro.setPisos(r.getCellAsString(9).orElse(null));
                                } catch (Exception ex) {
                                    registro.setPisos("");
                                }
                            }

                            registro.setPuertasVentanas(r.getCellAsString(10).orElse(null));

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(11).orElseThrow();
                                registro.setRevestimientos(String.valueOf(numericValue));
                            } catch (Exception e) {
                                try {
                                    registro.setRevestimientos(r.getCellAsString(11).orElse(null));
                                } catch (Exception ex) {
                                    registro.setRevestimientos("");
                                }
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(12).orElseThrow();
                                registro.setBanios(String.valueOf(numericValue));
                            } catch (Exception e) {
                                try {
                                    registro.setBanios(r.getCellAsString(12).orElse(null));
                                } catch (Exception ex) {
                                    registro.setBanios("");
                                }
                            }

                            System.out.println("" + registro.getCodigoContribuyente() + "- " + registro.getCodigoPredio());
                            try {
                                BigDecimal numericValue = r.getCellAsNumber(13).orElseThrow();
                                registro.setInstalacionesElectrinicasSanitarias(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setInstalacionesElectrinicasSanitarias(r.getCellAsString(13).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(14).orElseThrow();
                                registro.setAreaConstruidaPropia(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setAreaConstruidaPropia(r.getCellAsString(14).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(15).orElseThrow();
                                registro.setAreaConstruidaComun(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setAreaConstruidaComun(r.getCellAsString(15).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(16).orElseThrow();
                                registro.setValorUnitario(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setValorUnitario(r.getCellAsString(16).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(17).orElseThrow();
                                registro.setValorIncremento(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setValorIncremento(r.getCellAsString(17).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(18).orElseThrow();
                                registro.setPorcentajeDepreciacion(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setPorcentajeDepreciacion(r.getCellAsString(18).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(19).orElseThrow();
                                registro.setValorUnitarioDepreciado(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setValorUnitarioDepreciado(r.getCellAsString(19).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(20).orElseThrow();
                                registro.setValorTotalNivel(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setValorTotalNivel(r.getCellAsString(20).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(21).orElseThrow();
                                registro.setPorcentajeAreaComun(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setPorcentajeAreaComun(r.getCellAsString(21).orElse(null));
                            }

                            batchLista.add(registro);

                            if (batchLista != null && batchLista.size() >= 1000) {
                                Gson gson = new Gson();
                                String listaJson = gson.toJson(batchLista);
                                batchLista.clear();
                                cargaInformacionService.cargarArchivo(IDCarga, idDistrito, idTipoCarga, comentario, usuarioRegistro, listaJson);

                                listaJson = null;
                            }

                        });

                        if (batchLista != null && batchLista.size() > 0) {
                            Gson gson = new Gson();
                            String listaJson = gson.toJson(batchLista);
                            batchLista.clear();
                            cargaInformacionService.cargarArchivo(IDCarga, idDistrito, idTipoCarga, comentario, usuarioRegistro, listaJson);
                            listaJson = null;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                });
            }
        } else if (idTipoCarga.equals("0007")) {
            List<HabilitacionUrbanaRequest> batchLista = new ArrayList<>();

            final Integer IDCarga = cargaInformacionService.ObtenerIDCarga(idCarga, idDistrito, comentario, usuarioRegistro);

            try (ReadableWorkbook wb = new ReadableWorkbook(file.getInputStream())) {
                wb.getSheets().forEach(sheet -> {
                    try (Stream<Row> rows = sheet.openStream()) {

                        rows.skip(1).forEach(r -> {
                            HabilitacionUrbanaRequest registro = new HabilitacionUrbanaRequest();
                            try {
                                BigDecimal numericValue = r.getCellAsNumber(0).orElseThrow();
                                registro.setCodigoHabilitacionUrbanaDistrito(String.valueOf(numericValue));

                            } catch (Exception e) {
                                registro.setCodigoHabilitacionUrbanaDistrito(r.getCellAsString(0).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(1).orElseThrow();
                                registro.setCodigoHabilitacionUrbana(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setCodigoHabilitacionUrbana(r.getCellAsString(1).orElse(null));
                            }
                            System.out.println("" + registro.getCodigoHabilitacionUrbana());
                            System.out.println("" + registro.getCodigoHabilitacionUrbanaDistrito());
                            try {
                                BigDecimal numericValue = r.getCellAsNumber(2).orElseThrow();
                                registro.setTipoHabilitacionUrbana(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setTipoHabilitacionUrbana(r.getCellAsString(2).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(3).orElseThrow();
                                registro.setNombreHabilitacionUrbana(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setNombreHabilitacionUrbana(r.getCellAsString(3).orElse(null));
                            }

                            batchLista.add(registro);

                            if (batchLista != null && batchLista.size() >= 1000) {
                                Gson gson = new Gson();
                                String listaJson = gson.toJson(batchLista);
                                batchLista.clear();
                                cargaInformacionService.cargarArchivo(IDCarga, idDistrito, idTipoCarga, comentario, usuarioRegistro, listaJson);

                                listaJson = null;
                            }

                        });

                        if (batchLista != null && batchLista.size() > 0) {
                            Gson gson = new Gson();
                            String listaJson = gson.toJson(batchLista);
                            batchLista.clear();
                            cargaInformacionService.cargarArchivo(IDCarga, idDistrito, idTipoCarga, comentario, usuarioRegistro, listaJson);
                            listaJson = null;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                });
            }
        } else if (idTipoCarga.equals("0009")) {
            List<ObraComplementariaMaestro> batchLista = new ArrayList<>();

            final Integer IDCarga = cargaInformacionService.ObtenerIDCarga(idCarga, idDistrito, comentario, usuarioRegistro);

            try (ReadableWorkbook wb = new ReadableWorkbook(file.getInputStream())) {
                wb.getSheets().forEach(sheet -> {
                    try (Stream<Row> rows = sheet.openStream()) {

                        rows.skip(8).forEach(r -> {
                            ObraComplementariaMaestro registro = new ObraComplementariaMaestro();

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(0).orElseThrow();
                                registro.setCodigoObrascom_maestro(String.valueOf(numericValue));

                            } catch (Exception e) {
                                registro.setCodigoObrascom_maestro(r.getCellAsString(0).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(1).orElseThrow();
                                registro.setDescripcionObrascom_maestro(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setDescripcionObrascom_maestro(r.getCellAsString(1).orElse(null));
                            }
                            System.out.println("" + registro.getCodigoObrascom_maestro());
                            try {
                                BigDecimal numericValue = r.getCellAsNumber(2).orElseThrow();
                                registro.setUmedidaObrascom_maestro(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setUmedidaObrascom_maestro(r.getCellAsString(2).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(3).orElseThrow();
                                registro.setValorObrascom_maestro(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setValorObrascom_maestro(r.getCellAsString(3).orElse(null));
                            }

                            batchLista.add(registro);

                            if (batchLista != null && batchLista.size() >= 1000) {
                                Gson gson = new Gson();
                                String listaJson = gson.toJson(batchLista);
                                batchLista.clear();
                                cargaInformacionService.cargarArchivo(IDCarga, idDistrito, idTipoCarga, comentario, usuarioRegistro, listaJson);

                                listaJson = null;
                            }

                        });

                        if (batchLista != null && batchLista.size() > 0) {
                            Gson gson = new Gson();
                            String listaJson = gson.toJson(batchLista);
                            batchLista.clear();
                            cargaInformacionService.cargarArchivo(IDCarga, idDistrito, idTipoCarga, comentario, usuarioRegistro, listaJson);
                            listaJson = null;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                });
            }
        } else if (idTipoCarga.equals("0010")) {
            List<ObraComplementaria> batchLista = new ArrayList<>();

            final Integer IDCarga = cargaInformacionService.ObtenerIDCarga(idCarga, idDistrito, comentario, usuarioRegistro);

            try (ReadableWorkbook wb = new ReadableWorkbook(file.getInputStream())) {
                wb.getSheets().forEach(sheet -> {
                    try (Stream<Row> rows = sheet.openStream()) {

                        rows.skip(8).forEach(r -> {
                            ObraComplementaria registro = new ObraComplementaria();

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(0).orElseThrow();
                                registro.setCodigoContribuyente(String.valueOf(numericValue));

                            } catch (Exception e) {
                                registro.setCodigoContribuyente(r.getCellAsString(0).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(1).orElseThrow();
                                registro.setCodigoPredio(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setCodigoPredio(r.getCellAsString(1).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(2).orElseThrow();
                                registro.setCodigoObrascom_maestro(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setCodigoObrascom_maestro(r.getCellAsString(2).orElse(null));
                            }

                            try {
                                BigDecimal numericValue = r.getCellAsNumber(3).orElseThrow();
                                registro.setDescripcionObrascom_maestro(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setDescripcionObrascom_maestro(r.getCellAsString(3).orElse(null));
                            }
                            try {
                                BigDecimal numericValue = r.getCellAsNumber(4).orElseThrow();
                                registro.setMetrajeObrascom(String.valueOf(numericValue));
                            } catch (Exception e) {
                                registro.setMetrajeObrascom(r.getCellAsString(4).orElse(null));
                            }

                            batchLista.add(registro);

                            if (batchLista != null && batchLista.size() >= 1000) {
                                Gson gson = new Gson();
                                String listaJson = gson.toJson(batchLista);
                                batchLista.clear();
                                cargaInformacionService.cargarArchivo(IDCarga, idDistrito, idTipoCarga, comentario, usuarioRegistro, listaJson);

                                listaJson = null;
                            }

                        });

                        if (batchLista != null && batchLista.size() > 0) {
                            Gson gson = new Gson();
                            String listaJson = gson.toJson(batchLista);
                            batchLista.clear();
                            cargaInformacionService.cargarArchivo(IDCarga, idDistrito, idTipoCarga, comentario, usuarioRegistro, listaJson);
                            listaJson = null;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                });
            }
        }

        RespuestaApi result = new RespuestaApi<>(true, "Proceso Exitoso", null);
        return new ResponseEntity<>(result, HttpStatus.OK);

    }

    @PostMapping("listar")
    public ResponseEntity<RespuestaApi<List<CargaInformacion>>> listarUsuario(
            @RequestBody CargaInformacionFilter filtros) {
        List<CargaInformacion> lista = cargaInformacionService.listarCargaInformacionDistrito(filtros);
        RespuestaApi<List<CargaInformacion>> result = new RespuestaApi<List<CargaInformacion>>(true, "Success", lista);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PostMapping("procesarInformacion")
    public ResponseEntity<RespuestaApi> procesarLote(@RequestBody ProcesoInformacionRequest proceso) {
        Boolean existe = service.verificarArchivos(proceso.getIdCarga());
        if (existe.equals(true)) {
            service.IniciarProcesarLote(proceso.getIdCarga(), proceso.getUsuReg());

        } else {
            throw new BadRequest400("Tiene que subir los 4 Archivos del Distrito");
        }

        RespuestaApi result = new RespuestaApi<>(true, "Proceso Exitoso", null);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PostMapping("reProcesarInformacion")
    public ResponseEntity<RespuestaApi> ReprocesarLote(@RequestBody ProcesoInformacionRequest proceso) {
        service.ReProcesarLote(proceso.getIdCarga(), proceso.getUsuReg());
        RespuestaApi result = new RespuestaApi<>(true, "Proceso Exitoso", null);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

}
