package api.ArmonizacionCatastral.Controllers;
 
 

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import api.ArmonizacionCatastral.Model.Respuesta.RespuestaApi;
import api.ArmonizacionCatastral.Model.Usuario.UsuarioFilter;
import api.ArmonizacionCatastral.Model.Usuario.UsuarioRequest;
import api.ArmonizacionCatastral.Model.Usuario.UsuarioResponse;
import api.ArmonizacionCatastral.Model.Usuario.UsuarioUpdateRequest;
import api.ArmonizacionCatastral.Model.Usuario.UsuarioValidar;
import api.ArmonizacionCatastral.Model.Usuario.UsuarioRestablecer;
import api.ArmonizacionCatastral.Service.IUsuarioService;

import java.util.List;


@RestController
@RequestMapping("/usuario/")
public class UsuarioControllers {
	
	@Autowired
	private IUsuarioService IServiceUsuario;
	

	@PostMapping("registrar")  
 	public ResponseEntity<RespuestaApi> RegistrarUsuario(@RequestBody UsuarioRequest mantenimientoDTO)   {
		IServiceUsuario.registrarUsuario(mantenimientoDTO);

		RespuestaApi result = new RespuestaApi<>(  true, "Registro Exitoso",null );	
		return new ResponseEntity<>(result, HttpStatus.OK);
	}
        
        @PostMapping("restablecer")  
 	public ResponseEntity<RespuestaApi> RestablecerUsuario(@RequestBody UsuarioRestablecer mantenimientoDTO)   {
		IServiceUsuario.restablecerUsuario(mantenimientoDTO);

		RespuestaApi result = new RespuestaApi<>(  true, "Success",null );	
		return new ResponseEntity<>(result, HttpStatus.OK);
	}

	@PostMapping("actualizar")
	public ResponseEntity<RespuestaApi> ActualizarUsuario(@RequestBody UsuarioUpdateRequest mantenimientoDTO)   {
		IServiceUsuario.actualizarUsuario(mantenimientoDTO);

		RespuestaApi result = new RespuestaApi<>(  true, "Actualización Exitoso",null );
		return new ResponseEntity<>(result, HttpStatus.OK);
	}

	@PostMapping("actualizarEstado")
	public ResponseEntity<RespuestaApi> ActualizarEstadoUsuario(@RequestBody UsuarioRequest mantenimientoDTO)   {
		IServiceUsuario.actualizarUsuarioEstado(mantenimientoDTO);
		String mensaje   ;
		if(mantenimientoDTO.isEstado() == true){
			mensaje = "Activación de Usuario Exitoso";
		}else{
			mensaje = "Eliminación de Usuario Exitoso";
		}
		RespuestaApi result = new RespuestaApi<>(  true, mensaje,null );
		return new ResponseEntity<>(result, HttpStatus.OK);
	}

	@PostMapping("listar")
	public ResponseEntity<RespuestaApi<List<UsuarioResponse>>> listarUsuario( UsuarioFilter mantenimientoDTO)   {
		List<UsuarioResponse> lista  = IServiceUsuario.listarUsuario(mantenimientoDTO) ;
		RespuestaApi<List<UsuarioResponse>>  result = new RespuestaApi<List<UsuarioResponse>>(  true, "Success", lista );
		return new ResponseEntity<>(result, HttpStatus.OK);
	}
	
	@PostMapping("detalle")
	public ResponseEntity<RespuestaApi<UsuarioResponse>> listarUsuarioEntity( UsuarioFilter mantenimientoDTO)   {
		UsuarioResponse lista  = IServiceUsuario.listarUsuarioEntity(mantenimientoDTO);
		RespuestaApi<UsuarioResponse>  result = new RespuestaApi<UsuarioResponse>(  true, "Success", lista );
		return new ResponseEntity<>(result, HttpStatus.OK);
	}
	
	@PostMapping("validar")
	public ResponseEntity<RespuestaApi<UsuarioResponse>> listarUsuarioValidar( UsuarioValidar mantenimientoDTO)   {
		UsuarioResponse lista  = IServiceUsuario.listarUsuarioValidar(mantenimientoDTO);
		RespuestaApi<UsuarioResponse>  result = new RespuestaApi<UsuarioResponse>(  true, "Success", lista );
		return new ResponseEntity<>(result, HttpStatus.OK);
	}
 
	
}