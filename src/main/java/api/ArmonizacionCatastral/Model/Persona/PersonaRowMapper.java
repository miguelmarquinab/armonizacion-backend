package api.ArmonizacionCatastral.Model.Persona;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

public class PersonaRowMapper  implements RowMapper<PersonaResponse>{

	@Override
	public PersonaResponse mapRow(ResultSet rs, int rowNum) throws SQLException {
		PersonaResponse usuario = new PersonaResponse();
	        usuario.setNumeroDocumento(rs.getString("numerodocumento"));
 	        return usuario;
	}

}
