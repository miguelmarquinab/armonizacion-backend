package api.ArmonizacionCatastral.Repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementCallback;
import org.springframework.stereotype.Repository;

import api.ArmonizacionCatastral.Model.Persona.PersonaRequest;
import api.ArmonizacionCatastral.Model.Persona.PersonaResponse;
import api.ArmonizacionCatastral.Model.Persona.PersonaRowMapper;

@Repository
public class PersonaRepository {
	@Autowired
    private final JdbcTemplate jdbcTemplate;

	@Autowired
	public PersonaRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	public List<PersonaResponse> listarPersonas( ) {
		String sql = "SELECT * FROM original.fnc_contribuyentes_listardoc(  )";
		return jdbcTemplate.query(sql, new Object[]{ }, new PersonaRowMapper());
	}
	
	public List<PersonaResponse> listarPersonasJuridicas() {
		String sql = "SELECT * FROM original.fnc_contribuyentes_listardocjuri(  )";
		return jdbcTemplate.query(sql, new Object[]{ }, new PersonaRowMapper());
	}
	public void InsertarPersona(PersonaRequest persona) {
		String sql = "SELECT * FROM  parametrias.fnc_persona_insertar(?,?,?,?,?,?,?,?,?,?)";
		jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {  
																	            ps.setString(1, persona.getTipopersona());
																	            ps.setString(2, persona.getNombres());
																	            ps.setString(3, persona.getApellidopaterno());
																	            ps.setString(4, persona.getApellidomaterno());
																	            ps.setString(5, persona.getNrodoc());
																	            ps.setString(6, persona.getDireccion());
																	            ps.setString(7, persona.getEstadocivil());
																	            ps.setString(8, persona.getUbigeo());
																	            ps.setString(9, persona.getRestriccion());
																	            ps.setString(10, persona.getValido());
																	            ps.execute();
																	            return null;
																	        });
	 
	}
	public void InsertarPersonaJuridica(PersonaRequest persona) {
		String sql = "SELECT * FROM  parametrias.fnc_persona_juri_insertar(?,?,?,?,?,?,?,?,?,? , ?)";
		jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {  
																	            ps.setString(1, persona.getTipopersona());
																	            ps.setString(2, persona.getNombres());
																	            ps.setString(3, persona.getApellidopaterno());
																	            ps.setString(4, persona.getApellidomaterno());
																	            ps.setString(5, persona.getNrodoc());
																	            ps.setString(6, persona.getDireccion());
																	            ps.setString(7, persona.getEstadocivil());
																	            ps.setString(8, persona.getUbigeo());
																	            ps.setString(9, persona.getRestriccion());
																	            ps.setString(10, persona.getValido());
																	            ps.setString(11, persona.getTipoempresa());

																	            ps.execute();
																	            return null;
																	        });
		
	}
	public Integer VerificarExisteDocumento(  String nroDocumento) {
		String sql = "SELECT parametrias.fnc_contribuyentes_validardoc(?  )";
	     return jdbcTemplate.queryForObject(sql, Integer.class, nroDocumento );
	}
}
