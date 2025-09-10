package api.ArmonizacionCatastral.Service;

import java.util.List;

import api.ArmonizacionCatastral.Model.CargaInformacion.CargaInformacionFilter;
import api.ArmonizacionCatastral.Model.CargaInformacion.FiltroTipoDocumento;
import api.ArmonizacionCatastral.Model.General.Combo;
import api.ArmonizacionCatastral.Model.ParametrosGenerales.ParametrosGeneralesFilter;

public interface IParametrosGeneralesService {
	List<Combo> listarParametroXAgrupamiento (ParametrosGeneralesFilter filtrosCondicion) ;
	List<Combo> listarParametroMaestroXAgrupamiento (ParametrosGeneralesFilter filtrosCondicion) ;	
	List<Combo> listarLotedistrito (CargaInformacionFilter filtrosCondicion) ;
	List<Combo> listarLoteCerradoDistrito(CargaInformacionFilter filtrosCondicion) ;
	List<Combo> listarTipoValidaciones(FiltroTipoDocumento filtrosCondicion) ;

}
