package api.ArmonizacionCatastral.Repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import api.ArmonizacionCatastral.Model.General.Combo;
import api.ArmonizacionCatastral.Model.General.ComboRowMapper;
 
@Repository
public class DepartamentoRepository {
	@Autowired
    private final JdbcTemplate jdbcTemplate;

	@Autowired
	public DepartamentoRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	public List<Combo> listarDepartamento() {
		String sql = "SELECT * FROM parametrias.fnc_departamento_filter( )";
		return jdbcTemplate.query(sql,   new ComboRowMapper());
	}
}
