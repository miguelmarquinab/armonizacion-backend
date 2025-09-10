package api.ArmonizacionCatastral.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import api.ArmonizacionCatastral.Model.General.Combo;
import api.ArmonizacionCatastral.Repository.DepartamentoRepository;

@Service
public class DepartamentoServiceImpl implements IDepartamentoService{
	@Autowired
	private DepartamentoRepository repository;
	
	@Override
	public List<Combo> listarDepartamento() {
		return repository.listarDepartamento();
	}

}
