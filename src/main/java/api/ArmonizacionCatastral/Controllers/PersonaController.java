package api.ArmonizacionCatastral.Controllers;

import api.ArmonizacionCatastral.Excepciones.BadRequest400;
import api.ArmonizacionCatastral.Model.General.Combo;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import api.ArmonizacionCatastral.Model.ParametrosGenerales.ParametrosGeneralesFilter;
import api.ArmonizacionCatastral.Model.Persona.ConsultarResponse;
import api.ArmonizacionCatastral.Model.Persona.DatosPersona;
import api.ArmonizacionCatastral.Model.Persona.DatosPrincipalesResponse;
import api.ArmonizacionCatastral.Model.Persona.JsonResponse;
import api.ArmonizacionCatastral.Model.Persona.JsonResponseJuridica;
import api.ArmonizacionCatastral.Model.Persona.ObjetoPeticiones;
import api.ArmonizacionCatastral.Model.Persona.PersonaRequest;
import api.ArmonizacionCatastral.Model.Persona.PersonaResponse;
import api.ArmonizacionCatastral.Model.Persona.ResponseData;
import api.ArmonizacionCatastral.Model.Persona.ResponseDataJuridica;
import api.ArmonizacionCatastral.Model.Persona.RespuestaPideOficial;
import api.ArmonizacionCatastral.Model.Persona.RespuestaPideOficialError;
import api.ArmonizacionCatastral.Model.Respuesta.RespuestaApi;
import api.ArmonizacionCatastral.Service.IParametrosGeneralesService;
import api.ArmonizacionCatastral.Service.IPersonaService;
import java.net.URI;
import org.springframework.http.HttpMethod;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.client.RequestCallback;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/persona/")
public class PersonaController {

    @Autowired
    private IPersonaService service;

    @Autowired
    private IParametrosGeneralesService IServiceParametrosGenerales;

    @PostMapping("listarPersonasNaturalesLegales")
    public ResponseEntity<RespuestaApi> ListarContribuyenteNaturalesLegales() throws InterruptedException, JsonProcessingException {
        List<PersonaResponse> lista = service.listarPersonas();
        ParametrosGeneralesFilter filtro = new ParametrosGeneralesFilter();
        filtro.setCodigoAgrupamiento("0009");
        List<Combo> listaUsuariosValidos = IServiceParametrosGenerales.listarParametroXAgrupamiento(filtro);
        String numeroDocumemtoUsuarioPide = listaUsuariosValidos.get(0).getCodigo();

        System.out.println("LISTA DE CONTRIBUYENTES " + lista.size() + " : USUARIO: " + numeroDocumemtoUsuarioPide);

        int tamanioUsuario = listaUsuariosValidos.size();
        int inicio = 0;
        int contadorValidos = 0;

        for (PersonaResponse objeto : lista) {
            //int existeDocumento = service.VerificarExisteDocumento(objeto.getNumeroDocumento());
            int existeDocumento = 0;
            if (existeDocumento < 1 && inicio <= tamanioUsuario) {

                contadorValidos++;

                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.APPLICATION_JSON);
                String responseBody = null;
                try {
                    String url = "https://ws2.pide.gob.pe/Rest/RENIEC/Consultar?nuDniConsulta=" + objeto.getNumeroDocumento()
                            + "&nuDniUsuario=" + numeroDocumemtoUsuarioPide + "&nuRucUsuario=20607004430&password=" + numeroDocumemtoUsuarioPide + "&out=json";

                    ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);

                    responseBody = response.getBody();
                    ObjectMapper objectMapper = new ObjectMapper();
                    RespuestaPideOficial jsonResponse = objectMapper.readValue(responseBody, RespuestaPideOficial.class);

                    DatosPersona data = jsonResponse.getConsultarResponse().getReturno().getDatosPersona();
                    PersonaRequest nuevaPersona = new PersonaRequest();
                    nuevaPersona.setApellidopaterno(data.getApPrimer());
                    nuevaPersona.setApellidomaterno(data.getApSegundo());
                    nuevaPersona.setDireccion(data.getDireccion());
                    nuevaPersona.setEstadocivil(data.getEstadoCivil());
                    nuevaPersona.setNombres(data.getPrenombres());
                    nuevaPersona.setRestriccion(data.getRestriccion());
                    nuevaPersona.setUbigeo(data.getUbigeo());
                    nuevaPersona.setNrodoc(objeto.getNumeroDocumento());
                    nuevaPersona.setValido("SI");
                    nuevaPersona.setTipopersona("DNI");
                    service.InsertarPersona(nuevaPersona);
                    Thread.sleep(5);
                } catch (Exception e) {
                    ObjectMapper objectMapper = new ObjectMapper();
                    RespuestaPideOficialError jsonResponse = objectMapper.readValue(responseBody, RespuestaPideOficialError.class);
                    PersonaRequest nuevaPersona = new PersonaRequest();
                    nuevaPersona.setNrodoc(objeto.getNumeroDocumento());
                    nuevaPersona.setValido("NO");
                    nuevaPersona.setRestriccion(jsonResponse.getConsultarResponse().getReturno().getDeResultado() + " :" + numeroDocumemtoUsuarioPide);
                    service.InsertarPersona(nuevaPersona);
                }
                if (contadorValidos > 1002) {
                    contadorValidos = 0;
                    inicio++;
                    numeroDocumemtoUsuarioPide = listaUsuariosValidos.get(inicio).getCodigo();
                    System.out.println(numeroDocumemtoUsuarioPide);
                }

            } else {
                if (inicio > tamanioUsuario) {
                    throw new BadRequest400("Se agotaron las Peticiones");
                } 
            }
        }

        RespuestaApi result = new RespuestaApi(true, "Success", null);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PostMapping("listarPersonasJuridicas")
    public ResponseEntity<RespuestaApi> ListarContribuyenteJuridicos() throws InterruptedException {
        List<PersonaResponse> lista = service.listarPersonasJuridicas();
        int contadorValidos = 0;
        for (PersonaResponse objeto : lista) {
            contadorValidos++;
            int existeDocumento = service.VerificarExisteDocumento(objeto.getNumeroDocumento());

            if (existeDocumento < 1) {
                Thread.sleep(100);

                try {
                    RestTemplate restTemplate = new RestTemplate();

                    String url = "https://ws3.pide.gob.pe/Rest/Sunat/DatosPrincipales?numruc=" + objeto.getNumeroDocumento() + "&out=json";

                    ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);

                    // Verifica si la solicitud fue exitosa
                    if (response.getStatusCode().is2xxSuccessful()) {
                        try {
                            ObjectMapper objectMapper = new ObjectMapper();
                            DatosPrincipalesResponse jsonResponse = objectMapper.readValue(response.getBody(), DatosPrincipalesResponse.class);
          
                            PersonaRequest nuevaPersona = new PersonaRequest();
                            nuevaPersona.setApellidopaterno("");
                            nuevaPersona.setApellidomaterno("");
                            nuevaPersona.setDireccion(jsonResponse.getList().getMultiRef().getDdpNomvia().getValue());
                            nuevaPersona.setEstadocivil("");
                            nuevaPersona.setNombres(jsonResponse.getList().getMultiRef().getDdpNombre().getValue());
                            nuevaPersona.setRestriccion("");
                            nuevaPersona.setUbigeo("");
                            nuevaPersona.setNrodoc(objeto.getNumeroDocumento());
                            System.out.println(jsonResponse.getList().getMultiRef().getEsActivo().isValue());
                            if(jsonResponse.getList().getMultiRef().getEsActivo().isValue()){
                                   nuevaPersona.setValido("SI");
                            }else{
                                  nuevaPersona.setValido("NO");
                            }
                           
                            nuevaPersona.setTipopersona("RUC");
                            nuevaPersona.setTipoempresa("");
                            service.InsertarPersonaJuridica(nuevaPersona);

                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    } else {
                        // Manejo de errores (opcional)
                        throw new RuntimeException("Error al realizar la solicitud GET a: " + url);
                    }

                    System.out.println("" + contadorValidos + " - DOCUMENTO :" + objeto.getNumeroDocumento());
                } catch (Exception e) {
                    PersonaRequest nuevaPersona = new PersonaRequest();
                    nuevaPersona.setNrodoc(objeto.getNumeroDocumento());
                    nuevaPersona.setValido("NO");
                    nuevaPersona.setRestriccion(e.getMessage());
                    service.InsertarPersonaJuridica(nuevaPersona);
                }

            }
        }

        RespuestaApi result = new RespuestaApi(true, "Success", "TERMINO");
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @GetMapping("/pide/{nroDocumento}")
    public ResponseEntity<RespuestaApi> obtenerDatosPideDni(@PathVariable("nroDocumento") String nroDocumento) {
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        String responseBody = null;
        PersonaRequest nuevaPersona = new PersonaRequest();
        String url = "https://ws2.pide.gob.pe/Rest/RENIEC/Consultar?nuDniConsulta=" + nroDocumento
                + "&nuDniUsuario=73054068&nuRucUsuario=20607004430&password=73054068&out=json";
        try {
            ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);

            responseBody = response.getBody();
            ObjectMapper objectMapper = new ObjectMapper();
            RespuestaPideOficial jsonResponse = objectMapper.readValue(responseBody, RespuestaPideOficial.class);

            DatosPersona data = jsonResponse.getConsultarResponse().getReturno().getDatosPersona();
            System.out.println("" + data);
            nuevaPersona.setApellidopaterno(data.getApPrimer());
            nuevaPersona.setApellidomaterno(data.getApSegundo());
            nuevaPersona.setDireccion(data.getDireccion());
            nuevaPersona.setEstadocivil(data.getEstadoCivil());
            nuevaPersona.setNombres(data.getPrenombres());
            nuevaPersona.setRestriccion(data.getRestriccion());
            nuevaPersona.setUbigeo(data.getUbigeo());
            nuevaPersona.setNrodoc(nroDocumento);
            nuevaPersona.setFoto(data.getFoto());
            nuevaPersona.setValido("SI");
            nuevaPersona.setTipopersona("DNI");
        } catch (Exception e) {
            throw new BadRequest400("Persona no encontrada" + e);

        }
        RespuestaApi result = new RespuestaApi(true, "Exitoso",
                nuevaPersona);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @GetMapping("/sunat/{nroDocumento}")
    public ResponseEntity<RespuestaApi> DetalleContribuyenteJuridicos(@PathVariable("nroDocumento") String nroDocumento) throws InterruptedException {

        try {
            RestTemplate restTemplate = new RestTemplate();

            String url = "https://ws3.pide.gob.pe/Rest/Sunat/DatosPrincipales?numruc=" + nroDocumento + "&out=json";

            ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);

            // Verifica si la solicitud fue exitosa
            if (response.getStatusCode().is2xxSuccessful()) {
                try {
                    ObjectMapper objectMapper = new ObjectMapper();
                    DatosPrincipalesResponse jsonResponse = objectMapper.readValue(response.getBody(), DatosPrincipalesResponse.class);
                    RespuestaApi result = new RespuestaApi(true, "Exitoso",
                            jsonResponse);
                    return new ResponseEntity<>(result, HttpStatus.OK);

                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            } else {
                // Manejo de errores (opcional)
                throw new RuntimeException("Error al realizar la solicitud GET a: " + url);
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
