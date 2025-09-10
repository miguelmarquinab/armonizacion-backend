package api.ArmonizacionCatastral.Service;

import java.util.List;

import api.ArmonizacionCatastral.Model.General.Combo;
import api.ArmonizacionCatastral.Model.General.FilterCodigo;

public interface IDistritoService {
	List<Combo> listarDistrito(FilterCodigo filterProvincia) ;
	List<Combo> listarDistritoTodos(Integer idDistrito) ;
	
	
}
