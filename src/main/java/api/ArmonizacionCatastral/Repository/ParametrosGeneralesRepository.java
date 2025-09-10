package api.ArmonizacionCatastral.Repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import api.ArmonizacionCatastral.Model.CargaInformacion.CargaInformacionFilter;
import api.ArmonizacionCatastral.Model.CargaInformacion.ComboLoteRowMapper;
import api.ArmonizacionCatastral.Model.CargaInformacion.FiltroTipoDocumento;
import api.ArmonizacionCatastral.Model.General.Combo;
import api.ArmonizacionCatastral.Model.ParametrosGenerales.ParametrosGeneralesFilter;
import api.ArmonizacionCatastral.Model.ParametrosGenerales.ParametrosGeneralesRequest;
import api.ArmonizacionCatastral.Model.ParametrosGenerales.ParametrosGeneralesResponse;
import api.ArmonizacionCatastral.Model.ParametrosGenerales.ParametrosGeneralesRowMapper;
 
@Repository
public class ParametrosGeneralesRepository {
	@Autowired
    private final JdbcTemplate jdbcTemplate;

	@Autowired
	public ParametrosGeneralesRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	public List<Combo> listarParametroXAgrupamiento(ParametrosGeneralesFilter filtrosCondicion) {
		String sql = "SELECT * FROM parametrias.fnc_parametrosGenerales_filter(? )";
		return jdbcTemplate.query(sql, new Object[]{filtrosCondicion.getCodigoAgrupamiento()}, new ParametrosGeneralesRowMapper());
	}
	
	public List<Combo> listarLotedistrito(CargaInformacionFilter filtrosCondicion) {
		String sql = "SELECT * FROM original.fnc_cargar_informacion_lote(? )";
		return jdbcTemplate.query(sql, new Object[]{filtrosCondicion.getIdDistrito()}, new ComboLoteRowMapper());
	}
	
	public List<Combo> listarLoteCerradoDistrito(CargaInformacionFilter filtrosCondicion) {
		String sql = "SELECT * FROM original.fnc_cargar_informacion_loteCerrado(? )";
		return jdbcTemplate.query(sql, new Object[]{filtrosCondicion.getIdDistrito()}, new ComboLoteRowMapper());
	}
	
	public List<Combo> listarTipoValidaciones(FiltroTipoDocumento filtrosCondicion) {
		String sql = "SELECT * FROM original.fnc_validacion_tipoArchivo(? )";
		return jdbcTemplate.query(sql, new Object[]{filtrosCondicion.getCodigoTipoArchivo()}, new ComboLoteRowMapper());
	}
	
	
	public List<Combo> listarParametroMaestroXAgrupamiento(ParametrosGeneralesFilter filtrosCondicion) {
		String sql = "SELECT * FROM parametrias.fnc_parametrosmaestros_filter(? )";
		return jdbcTemplate.query(sql, new Object[]{filtrosCondicion.getCodigoAgrupamiento()}, new ParametrosGeneralesRowMapper());
	}
	
}
