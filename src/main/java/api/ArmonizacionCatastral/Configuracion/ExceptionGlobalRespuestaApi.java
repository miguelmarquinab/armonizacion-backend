package api.ArmonizacionCatastral.Configuracion;

 
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import api.ArmonizacionCatastral.Excepciones.Exception400;
import api.ArmonizacionCatastral.Model.Respuesta.RespuestaApi;
  
 
 
 
@ControllerAdvice
public class ExceptionGlobalRespuestaApi {
	RespuestaApi result;
	
	@ExceptionHandler(Exception.class)
    public ResponseEntity<RespuestaApi> handleException(Exception ex) {
		result = new RespuestaApi<>(  false, " " + ex.getMessage() , null);
		return new ResponseEntity<>(result, HttpStatus.BAD_REQUEST);
		
     }

	@ExceptionHandler
	public ResponseEntity<RespuestaApi> Exceptiones400(Exception400 ex ) {
		result = new RespuestaApi<>(  false, " " + ex.getMessage() , null);
		return new ResponseEntity<>(result, HttpStatus.BAD_REQUEST);
	}
	 
}
