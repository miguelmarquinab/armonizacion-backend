package api.ArmonizacionCatastral.Controllers;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import api.ArmonizacionCatastral.Model.General.Combo;
import api.ArmonizacionCatastral.Model.General.FilterCodigo;
import api.ArmonizacionCatastral.Model.General.FilterDistrito;
import api.ArmonizacionCatastral.Model.Respuesta.RespuestaApi;
import api.ArmonizacionCatastral.Service.IDistritoService;

@RestController
@RequestMapping("/distrito/")
public class DistritoControllers {
	@Autowired
	private IDistritoService serviceDistrito;
	
	Logger logger = LoggerFactory.getLogger(Combo.class);
	
	@PostMapping("listar")
	public ResponseEntity<RespuestaApi<List<Combo>>> listarDistrito( @RequestBody FilterCodigo filtro)   {
		List<Combo> lista  = serviceDistrito.listarDistrito(filtro);
		RespuestaApi<List<Combo>>  result = new RespuestaApi<List<Combo>>(  true, "Success", lista );
		return new ResponseEntity<>(result, HttpStatus.OK);
	}
	
	@PostMapping("listarTodos")
	public ResponseEntity<RespuestaApi<List<Combo>>> listarDistritoTodos(@RequestBody FilterDistrito filtro  )   {
               System.out.println("VALOR DEL ID DEL DISTRITO"+filtro.getIdDistrito());
		List<Combo> lista  = serviceDistrito.listarDistritoTodos(filtro.getIdDistrito()== null? 0 :filtro.getIdDistrito());
		RespuestaApi<List<Combo>>  result = new RespuestaApi<List<Combo>>(  true, "Success", lista );
		return new ResponseEntity<>(result, HttpStatus.OK);
	}
}
