package api.ArmonizacionCatastral.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import api.ArmonizacionCatastral.Model.General.Combo;
import api.ArmonizacionCatastral.Model.Respuesta.RespuestaApi;
import api.ArmonizacionCatastral.Service.IDepartamentoService;


@RestController
@RequestMapping("/departamento/")
public class DepartamentoControllers {
	@Autowired
	private IDepartamentoService serviceDepartamento;
	
	@PostMapping("listar")
	public ResponseEntity<RespuestaApi<List<Combo>>> listarDepartamento( )   {
		List<Combo> lista  = serviceDepartamento.listarDepartamento();
		RespuestaApi<List<Combo>>  result = new RespuestaApi<List<Combo>>(  true, "Success", lista );
		return new ResponseEntity<>(result, HttpStatus.OK);
	}
	
	
}
