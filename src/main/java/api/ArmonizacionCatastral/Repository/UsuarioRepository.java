package api.ArmonizacionCatastral.Repository;

 
import java.util.List;

import api.ArmonizacionCatastral.Model.Usuario.UsuarioDetalleRowMapper;
import api.ArmonizacionCatastral.Model.Usuario.UsuarioEntidadRowMapper;
import api.ArmonizacionCatastral.Model.Usuario.UsuarioFilter;
import api.ArmonizacionCatastral.Model.Usuario.UsuarioResponse;
import api.ArmonizacionCatastral.Model.Usuario.UsuarioRowMapper;
import api.ArmonizacionCatastral.Model.Usuario.UsuarioUpdateRequest;
import api.ArmonizacionCatastral.Model.Usuario.UsuarioValidar;
import api.ArmonizacionCatastral.Model.Usuario.UsuarioRestablecer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementCallback;
import org.springframework.stereotype.Repository;

import api.ArmonizacionCatastral.Model.Usuario.UsuarioRequest;
import api.ArmonizacionCatastral.Security.Argon2Util;



@Repository
public class UsuarioRepository {
	@Autowired
    private final JdbcTemplate jdbcTemplate;
        
        @Autowired
        private Argon2Util argon2Util;

	@Autowired
	public UsuarioRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	public void registrarUsuario(UsuarioRequest mantenimientoDTO) {
		String sql = "SELECT parametrias.fnc_usuario_insert(?, ?, ?, ?, ? , ?, ?, ? , ?)";
		jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setString(1, mantenimientoDTO.getCodigoUsuario());
            ps.setString(2, argon2Util.encodePassword(mantenimientoDTO.getContrasenia()));//kvicente
            ps.setString(3, mantenimientoDTO.getRol());
            ps.setString(4, mantenimientoDTO.getCorreoEletronico());
            ps.setString(5, mantenimientoDTO.getUsuReg());
            ps.setString(6, mantenimientoDTO.getNombresCompletos());
            ps.setString(7, mantenimientoDTO.getApellidoPaterno());
            ps.setString(8, mantenimientoDTO.getApellidoMaterno());
            ps.setInt(9, mantenimientoDTO.getIdDistrito());
            ps.execute();
            return null;
        });
		
	}
        
        public void restablecerUsuario(UsuarioRestablecer mantenimientoDTO) {
		String sql = "SELECT parametrias.fnc_usuario_updatecontrasenia(?, ? ,?)";
		jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, mantenimientoDTO.getIdUsuario());
            ps.setString(2, argon2Util.encodePassword(mantenimientoDTO.getContrasenia()));//kvicente
            ps.setString(3, mantenimientoDTO.getUsuReg());
            ps.execute();
            return null;
        });
		
	}

	public void actualizarUsuario(UsuarioUpdateRequest mantenimientoDTO) {
		String sql = "SELECT parametrias.fnc_usuario_update( ?, ?, ?, ?, ?, ? , ?, ?, ? , ?)";		
		jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, mantenimientoDTO.getIdUsuario());
            ps.setString(2, null);
            ps.setString(3, mantenimientoDTO.getRol());
            ps.setString(4, mantenimientoDTO.getCorreoEletronico());
            ps.setBoolean(5, mantenimientoDTO.isEstado());
            ps.setString(6, mantenimientoDTO.getUsuMod());
            ps.setString(7, mantenimientoDTO.getNombresCompletos());
            ps.setString(8, mantenimientoDTO.getApellidoPaterno());
            ps.setString(9, mantenimientoDTO.getApellidoMaterno());
             ps.setInt(10, mantenimientoDTO.getIdDistrito());
            ps.execute();
            return null;
        });
	}

	public void actualizarUsuarioEstado(UsuarioRequest mantenimientoDTO) {
		String sql = "SELECT parametrias.fnc_usuario_update_estado(?, ? ,?)";
		jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, mantenimientoDTO.getIdUsuario());
            ps.setString(2, mantenimientoDTO.getUsuMod());
            ps.setBoolean(3, mantenimientoDTO.isEstado());
            ps.execute();
            return null;
        });
		
	}

	public List<UsuarioResponse> listarUsuario(UsuarioFilter filtrosBusqueda) {
		String sql = "SELECT * FROM parametrias.fnc_usuario_filter(?, ? ,? ,? , ?)";
		return jdbcTemplate.query(sql, new Object[]{filtrosBusqueda.getCodigoUsuario(), filtrosBusqueda.getRol() , filtrosBusqueda.getNumeroPagina() , filtrosBusqueda.getTamanioPagina() , filtrosBusqueda.getIdDistrito()  }, new UsuarioRowMapper());
	}
	public  UsuarioResponse listarUsuarioEntity(UsuarioFilter filtrosBusqueda) {
		String sql = "SELECT * FROM parametrias.fnc_usuario_entity(? )";
		return   jdbcTemplate.queryForObject(sql, new Object[]{filtrosBusqueda.getIdUsuario() }, new UsuarioEntidadRowMapper());
	}

	public UsuarioResponse listarUsuarioValidar(UsuarioValidar filtrosBusqueda) {
		//String sql = "SELECT * FROM parametrias.fnc_usuario_validar(? , ? )";
                System.out.println(""+filtrosBusqueda.getCorreoElectronico());
		String sql = "SELECT * FROM parametrias.fnc_usuario_validar(? , ? )";//kvicente
		 
                //    return   jdbcTemplate.queryForObject(sql, new Object[]{filtrosBusqueda.getCorreoElectronico() , filtrosBusqueda.getContrasenia() }, new UsuarioDetalleRowMapper());
		return   jdbcTemplate.queryForObject(sql, new Object[]{filtrosBusqueda.getCorreoElectronico() , "" }, new UsuarioDetalleRowMapper());//kvicente
		 
	}



}
