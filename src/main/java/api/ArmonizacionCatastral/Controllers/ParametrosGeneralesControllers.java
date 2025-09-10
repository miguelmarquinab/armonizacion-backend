package api.ArmonizacionCatastral.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import api.ArmonizacionCatastral.Model.CargaInformacion.CargaInformacionFilter;
import api.ArmonizacionCatastral.Model.CargaInformacion.FiltroTipoDocumento;
import api.ArmonizacionCatastral.Model.General.Combo;
import api.ArmonizacionCatastral.Model.ParametrosGenerales.ParametrosGeneralesFilter;
import api.ArmonizacionCatastral.Model.Respuesta.RespuestaApi;
import api.ArmonizacionCatastral.Service.IParametrosGeneralesService;
 
@RestController
@RequestMapping("/parametrosGenerales/")
public class ParametrosGeneralesControllers {
	@Autowired
	private IParametrosGeneralesService IServiceParametrosGenerales;
	
	
	@PostMapping("listar")
	public ResponseEntity<RespuestaApi<List<Combo>>> listarParametroXAgrupamiento(@RequestBody ParametrosGeneralesFilter mantenimientoDTO)   {
		List<Combo> lista  = IServiceParametrosGenerales.listarParametroXAgrupamiento(mantenimientoDTO);
		RespuestaApi<List<Combo>>  result = new RespuestaApi<List<Combo>>(  true, "Success", lista );
		return new ResponseEntity<>(result, HttpStatus.OK);
	}
	
	@PostMapping("maestros/listar")
	public ResponseEntity<RespuestaApi<List<Combo>>> listarParametroMaestroXAgrupamiento(@RequestBody ParametrosGeneralesFilter mantenimientoDTO)   {
		List<Combo> lista  = IServiceParametrosGenerales.listarParametroMaestroXAgrupamiento(mantenimientoDTO);
		RespuestaApi<List<Combo>>  result = new RespuestaApi<List<Combo>>(  true, "Success", lista );
		return new ResponseEntity<>(result, HttpStatus.OK);
	}
	
	
	@PostMapping("listarLote")
	public ResponseEntity<RespuestaApi<List<Combo>>> listarCargaInformacionLote(@RequestBody CargaInformacionFilter mantenimientoDTO)   {
		List<Combo> lista  = IServiceParametrosGenerales.listarLotedistrito(mantenimientoDTO);
		RespuestaApi<List<Combo>>  result = new RespuestaApi<List<Combo>>(  true, "Success", lista );
		return new ResponseEntity<>(result, HttpStatus.OK);
	}
	
	@PostMapping("listarLoteCerrado")
	public ResponseEntity<RespuestaApi<List<Combo>>> listarLoteCerradoDistrito(@RequestBody CargaInformacionFilter mantenimientoDTO)   {
		List<Combo> lista  = IServiceParametrosGenerales.listarLoteCerradoDistrito(mantenimientoDTO);
		RespuestaApi<List<Combo>>  result = new RespuestaApi<List<Combo>>(  true, "Success", lista );
		return new ResponseEntity<>(result, HttpStatus.OK);
	}
	
	@PostMapping("listarTipoValidaciones")
	public ResponseEntity<RespuestaApi<List<Combo>>> listarLoteCerradoDistrito(@RequestBody FiltroTipoDocumento mantenimientoDTO)   {
		List<Combo> lista  = IServiceParametrosGenerales.listarTipoValidaciones(mantenimientoDTO);
		RespuestaApi<List<Combo>>  result = new RespuestaApi<List<Combo>>(  true, "Success", lista );
		return new ResponseEntity<>(result, HttpStatus.OK);
	}
	
}
