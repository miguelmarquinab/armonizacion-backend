package api.ArmonizacionCatastral.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import api.ArmonizacionCatastral.Model.General.Combo;
import api.ArmonizacionCatastral.Model.General.FilterCodigo;
import api.ArmonizacionCatastral.Repository.DistritoRepository;

@Service
public class DistritoServiceImpl implements IDistritoService {
	@Autowired
	private DistritoRepository repository;  
	
	@Override
	public List<Combo> listarDistrito(FilterCodigo filterProvincia) {
		return repository.listarDistrito(filterProvincia);
	}

	@Override
	public List<Combo> listarDistritoTodos(Integer idDistrito) {
		return repository.listarDistritoTodos(idDistrito );
	}

}
