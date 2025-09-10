package api.ArmonizacionCatastral.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import api.ArmonizacionCatastral.Model.General.Combo;
import api.ArmonizacionCatastral.Model.General.FilterCodigo;
import api.ArmonizacionCatastral.Repository.ProvinciaRepository;

@Service
public class ProvinciaServiceImpl implements IProvinciaService {
	@Autowired
	private ProvinciaRepository repository; 
	
	@Override
	public List<Combo> listarProvincia(FilterCodigo filterDepartamento) {
		return repository.listarProvincia(filterDepartamento);
	}

}
