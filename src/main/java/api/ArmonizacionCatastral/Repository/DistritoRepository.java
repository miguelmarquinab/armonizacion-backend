package api.ArmonizacionCatastral.Repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import api.ArmonizacionCatastral.Model.General.Combo;
import api.ArmonizacionCatastral.Model.General.ComboRowMapper;
import api.ArmonizacionCatastral.Model.General.FilterCodigo;

@Repository
public class DistritoRepository {
	@Autowired
    private final JdbcTemplate jdbcTemplate;

	@Autowired
	public DistritoRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	public List<Combo> listarDistrito(FilterCodigo filterProvincia) {
		String sql = "SELECT * FROM parametrias.fnc_distrito_filter(? )";
		return jdbcTemplate.query(sql,  new Object[]{filterProvincia.getCodigo()},   new ComboRowMapper());
	}
	public List<Combo> listarDistritoTodos(Integer idDistrito ) {
            System.out.println("VALOR DEL ID DEL DISTRITO"+idDistrito);
		String sql = "SELECT * FROM parametrias.fnc_distrito_filtertodos(?)";
		return jdbcTemplate.query(sql ,  new Object[]{idDistrito}, new ComboRowMapper());
	}
}
