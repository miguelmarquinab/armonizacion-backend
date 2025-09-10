package api.ArmonizacionCatastral.Repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementCallback;
import org.springframework.stereotype.Repository;

import api.ArmonizacionCatastral.Model.CargaInformacion.CargaInformacion;
import api.ArmonizacionCatastral.Model.CargaInformacion.CargaInformacionFilter;
import api.ArmonizacionCatastral.Model.CargaInformacion.CargaInformacionRowMapper;


@Repository
public class CargaInformacionRepository {
	@Autowired
    private final JdbcTemplate jdbcTemplate;

	@Autowired
	public CargaInformacionRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	public void cargarArchivo(int idCarga ,int idDistrito, String idTipoCarga, String comentario, String usuarioRegistro,
			  				  String archivoAdjuntando) {
		String sql = "SELECT original.fnc_cargar_informacion_insertar(?, ?, ?, ?, ? ::json , ? )";
		jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, idDistrito);
            ps.setString(2, idTipoCarga);
            ps.setString(3, comentario);
            ps.setString(4, usuarioRegistro);
            ps.setString(5, archivoAdjuntando);
            ps.setInt(6, idCarga);
            ps.execute();
            return null;
        });
 
 }
	public List<CargaInformacion> listarCargaInformacionDistrito(CargaInformacionFilter filtrosCondicion) {
		String sql = "SELECT * FROM original.fnc_carga_informacion_filter(? , ? , ?)";
		return jdbcTemplate.query(sql, new Object[]{filtrosCondicion.getIdDistrito(),filtrosCondicion.getNumeroPagina(),filtrosCondicion.getTamanioPagina()}, new CargaInformacionRowMapper());
	}
	
	public String VerificarCarga(Integer idDistrito ,Integer idCarga, String idTipoArchivo) {
		 String sql = "SELECT original.fnc_validar_cargar(? , ? ,?)";
	     return jdbcTemplate.queryForObject(sql, String.class, idDistrito, idCarga ,idTipoArchivo);
	}
	
	public int ObtenerIDCarga(int idCarga ,int idDistrito,   String comentario, String usuarioRegistro) {
		 String sql = "SELECT original.fnc_cargar_informacion_principal_insertar(? , ? ,? , ?)";
	     return jdbcTemplate.queryForObject(sql, int.class, idDistrito, comentario ,usuarioRegistro , idCarga);
	}
	
	public Integer ObtenerIDCarga(Integer idDistrito, String idTipoArchivo) {
		String sql = "SELECT original.fnc_cargar_informacion_id(? , ?  )";
	     return jdbcTemplate.queryForObject(sql, Integer.class, idDistrito ,idTipoArchivo);
	}
	
}
