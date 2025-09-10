package api.ArmonizacionCatastral.Model.Usuario;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

public class UsuarioDetalleRowMapper implements RowMapper<UsuarioResponse>{

	@Override
	public UsuarioResponse mapRow(ResultSet rs, int rowNum) throws SQLException {
		 UsuarioResponse usuario = new UsuarioResponse();
	        usuario.setIdUsuario(rs.getInt("idusuario"));
	        usuario.setUsuario(rs.getString("usuario"));
                usuario.setContrasenia(rs.getString("contrasenia"));//kvicente
	        usuario.setRol(rs.getString("rol"));
	        usuario.setNombreRol(rs.getString("nombrerol"));
	        usuario.setCorreoEletronico(rs.getString("correo"));
	        usuario.setNombreEstado(rs.getString("nombreestado"));
	        usuario.setNombresCompletos(rs.getString("nombres"));
	        usuario.setApellidoPaterno(rs.getString("apellidopaterno"));
	        usuario.setApellidoMaterno(rs.getString("apellidomaterno"));
	        usuario.setEstado(rs.getBoolean("estado"));
                usuario.setIdDistrito(rs.getInt("iddistrito"));

 	        return usuario;
	}

}
