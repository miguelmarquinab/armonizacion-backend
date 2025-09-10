package api.ArmonizacionCatastral.Service;

import java.util.List;

import api.ArmonizacionCatastral.Model.Persona.PersonaRequest;
import api.ArmonizacionCatastral.Model.Persona.PersonaResponse;

public interface IPersonaService {
	public List<PersonaResponse> listarPersonas( );
	public List<PersonaResponse> listarPersonasJuridicas( );
	public void InsertarPersona(PersonaRequest persona);
	public void InsertarPersonaJuridica(PersonaRequest persona);
	public int VerificarExisteDocumento(  String nroDocumento);
}
