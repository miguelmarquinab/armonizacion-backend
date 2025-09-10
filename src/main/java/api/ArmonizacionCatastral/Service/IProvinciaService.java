package api.ArmonizacionCatastral.Service;

import java.util.List;

import api.ArmonizacionCatastral.Model.General.Combo;
import api.ArmonizacionCatastral.Model.General.FilterCodigo;

public interface IProvinciaService {
	List<Combo> listarProvincia(FilterCodigo filterDepartamento) ;
}
