package api.ArmonizacionCatastral.Model.Usuario;

import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioRowMapper implements RowMapper<UsuarioResponse> {
    @Override
    public UsuarioResponse mapRow(ResultSet rs, int rowNum) throws SQLException {
        UsuarioResponse usuario = new UsuarioResponse();
        usuario.setIdUsuario(rs.getInt("idusuario"));
        usuario.setUsuario(rs.getString("usuario"));
        usuario.setRol(rs.getString("rol"));
        usuario.setNombreRol(rs.getString("nombrerol"));
        usuario.setCorreoEletronico(rs.getString("Correo"));
        usuario.setNombreEstado(rs.getString("nombreestado"));
        usuario.setNombresCompletos(rs.getString("nombres"));
        usuario.setApellidoPaterno(rs.getString("apellidopaterno"));
        usuario.setApellidoMaterno(rs.getString("apellidomaterno"));
        usuario.setEstado(rs.getBoolean("estado"));
        usuario.setTotalRegistros(rs.getInt("totalcarga"));
        return usuario;
    }
}
