package api.ArmonizacionCatastral.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import api.ArmonizacionCatastral.Model.CargaInformacion.CargaInformacionFilter;
import api.ArmonizacionCatastral.Model.CargaInformacion.FiltroTipoDocumento;
import api.ArmonizacionCatastral.Model.General.Combo;
import api.ArmonizacionCatastral.Model.ParametrosGenerales.ParametrosGeneralesFilter;
import api.ArmonizacionCatastral.Model.ParametrosGenerales.ParametrosGeneralesRequest;
import api.ArmonizacionCatastral.Model.ParametrosGenerales.ParametrosGeneralesResponse;
import api.ArmonizacionCatastral.Repository.ParametrosGeneralesRepository;

@Service
public class ParametrosGeneralesServiceImpl implements IParametrosGeneralesService {
	@Autowired
	private ParametrosGeneralesRepository repository;
	
	@Override
	public List<Combo> listarParametroXAgrupamiento(ParametrosGeneralesFilter filtrosCondicion) {
		return repository.listarParametroXAgrupamiento(filtrosCondicion);
	}

	@Override
	public List<Combo> listarLotedistrito(CargaInformacionFilter filtrosCondicion) {
		return repository.listarLotedistrito(filtrosCondicion);
	}

	@Override
	public List<Combo> listarLoteCerradoDistrito(CargaInformacionFilter filtrosCondicion) {
		return repository.listarLoteCerradoDistrito(filtrosCondicion);
	}

	@Override
	public List<Combo> listarTipoValidaciones(FiltroTipoDocumento filtrosCondicion) {
		return repository.listarTipoValidaciones(filtrosCondicion);
	}

	@Override
	public List<Combo> listarParametroMaestroXAgrupamiento(ParametrosGeneralesFilter filtrosCondicion) {
		return repository.listarParametroMaestroXAgrupamiento(filtrosCondicion);
	}

}
