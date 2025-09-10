package api.ArmonizacionCatastral.Repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import api.ArmonizacionCatastral.Model.General.Combo;
import api.ArmonizacionCatastral.Model.General.ComboRowMapper;
import api.ArmonizacionCatastral.Model.General.FilterCodigo;

@Repository
public class ProvinciaRepository {
	@Autowired
    private final JdbcTemplate jdbcTemplate;

	@Autowired
	public ProvinciaRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	public List<Combo> listarProvincia(FilterCodigo filterDepartamento) {
		String sql = "SELECT * FROM parametrias.fnc_provincia_filter(? )";
		return jdbcTemplate.query(sql,  new Object[]{filterDepartamento.getCodigo()},   new ComboRowMapper());
	}
	
}
