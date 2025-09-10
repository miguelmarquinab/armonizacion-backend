package api.ArmonizacionCatastral.Herramienta;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import api.ArmonizacionCatastral.Model.Respuesta.RespuestaApi;

@Component
public class RespuestaGeneral {
	public ResponseEntity<RespuestaApi> Error_400(String message) {
		RespuestaApi result = new RespuestaApi<>(false, message, null);
		return new ResponseEntity<>(result, HttpStatus.BAD_REQUEST);
		
		 
	}
	 
	public ResponseEntity<RespuestaApi> Error_404(String message) {
		RespuestaApi result = new RespuestaApi<>(false, message, null);
		return new ResponseEntity<>(result, HttpStatus.NOT_FOUND);
	}
	
}
