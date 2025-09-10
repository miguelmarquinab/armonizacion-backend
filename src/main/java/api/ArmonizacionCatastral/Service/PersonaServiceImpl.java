package api.ArmonizacionCatastral.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import api.ArmonizacionCatastral.Model.Persona.PersonaRequest;
import api.ArmonizacionCatastral.Model.Persona.PersonaResponse;
import api.ArmonizacionCatastral.Repository.PersonaRepository;

@Service
public class PersonaServiceImpl implements IPersonaService {

	@Autowired
	private PersonaRepository repository;
	
	@Override
	public List<PersonaResponse> listarPersonas() {
 		return repository.listarPersonas();
	}

	@Override
	public void InsertarPersona(PersonaRequest persona) {
		repository.InsertarPersona(persona);
		
	}

	@Override
	public int VerificarExisteDocumento(String nroDocumento) {
 		return repository.VerificarExisteDocumento(nroDocumento);
	}

	@Override
	public List<PersonaResponse> listarPersonasJuridicas() {
		return repository.listarPersonasJuridicas();
	}

	@Override
	public void InsertarPersonaJuridica(PersonaRequest persona) {
		repository.InsertarPersonaJuridica(persona);
		
	}

}
