package api.ArmonizacionCatastral.Model.General;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

public class ComboRowMapper implements RowMapper<Combo>  {

	@Override
	public Combo mapRow(ResultSet rs, int rowNum) throws SQLException {
		Combo combo = new Combo();
		combo.setCodigo(rs.getString("codigo"));
		combo.setNombre(rs.getString("nombre"));
	    return combo;
	}

}
