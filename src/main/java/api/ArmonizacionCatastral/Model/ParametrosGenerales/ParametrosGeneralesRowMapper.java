package api.ArmonizacionCatastral.Model.ParametrosGenerales;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import api.ArmonizacionCatastral.Model.General.Combo;

 
public class ParametrosGeneralesRowMapper  implements RowMapper<Combo> {

	@Override
	public Combo mapRow(ResultSet rs, int rowNum) throws SQLException {
		Combo combo = new Combo();
		combo.setCodigo(rs.getString("codigoespecifico"));
		combo.setNombre(rs.getString("abreviatura"));
	    return combo;
	}

}
