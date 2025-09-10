package api.ArmonizacionCatastral.Service;

import api.ArmonizacionCatastral.Model.General.ActualizaEstadoMasivo;
import java.util.List;

import api.ArmonizacionCatastral.Model.General.ActualizarRegistro;
import api.ArmonizacionCatastral.Model.General.EliminarRegistro;
import api.ArmonizacionCatastral.Model.General.FilterID;
import api.ArmonizacionCatastral.Model.InformacionProcesada.FilterRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.habilitacionurbana.HabilitacionUrbanaDetalleResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.habilitacionurbana.HabilitacionUrbanaRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.habilitacionurbana.HabilitacionUrbanaResponse;

public interface IHabilitacionUrbanaService {
	List<HabilitacionUrbanaResponse> ListarHabilitacionUrbana(FilterRequest filterDepartamento) ;
	HabilitacionUrbanaDetalleResponse DetalleHabilitacionUrbana(FilterID filtro);
	void ActualizarHabilitacionUrbana(HabilitacionUrbanaRequest detalle) ;
	void EliminarHabilitacionUrbana(EliminarRegistro detalle);
	void ActualizarEstadoRegistro(ActualizarRegistro detalle) ;
        void ActualizarEstadoRegistroMasivo(ActualizaEstadoMasivo detalle);
}
