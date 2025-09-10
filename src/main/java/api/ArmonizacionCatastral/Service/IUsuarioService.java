package api.ArmonizacionCatastral.Service;

import api.ArmonizacionCatastral.Model.Usuario.UsuarioFilter;
import api.ArmonizacionCatastral.Model.Usuario.UsuarioRequest;
import api.ArmonizacionCatastral.Model.Usuario.UsuarioResponse;
import api.ArmonizacionCatastral.Model.Usuario.UsuarioUpdateRequest;
import api.ArmonizacionCatastral.Model.Usuario.UsuarioValidar;
import api.ArmonizacionCatastral.Model.Usuario.UsuarioRestablecer;

import java.util.List;

public interface IUsuarioService {

	void registrarUsuario (UsuarioRequest mantenimientoDTO) ;
void restablecerUsuario (UsuarioRestablecer mantenimientoDTO) ;
	void actualizarUsuario (UsuarioUpdateRequest mantenimientoDTO) ;
	void actualizarUsuarioEstado (UsuarioRequest mantenimientoDTO) ;
	List<UsuarioResponse> listarUsuario (UsuarioFilter mantenimientoDTO) ;
	UsuarioResponse listarUsuarioEntity(UsuarioFilter filtrosBusqueda);
	UsuarioResponse listarUsuarioValidar(UsuarioValidar filtrosBusqueda);
        UsuarioResponse validarUsuarioJWT(String cdoigoUsuario);
	
}
