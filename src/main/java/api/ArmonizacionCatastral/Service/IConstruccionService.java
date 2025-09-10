package api.ArmonizacionCatastral.Service;

import api.ArmonizacionCatastral.Model.General.ActualizaEstadoMasivo;
import java.util.List;

import api.ArmonizacionCatastral.Model.General.ActualizarRegistro;
import api.ArmonizacionCatastral.Model.General.EliminarRegistro;
import api.ArmonizacionCatastral.Model.General.FilterID;
import api.ArmonizacionCatastral.Model.InformacionProcesada.FilterRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.construcciones.ConstruccionesRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.construcciones.ConstruccionesResponse;
 

public interface IConstruccionService {
	List<ConstruccionesResponse> ListarConstrucciones(FilterRequest filter) ;
	ConstruccionesResponse DetalleConstrucciones(FilterID detalle) ;
	void ActualizarConstrucciones(ConstruccionesRequest detalle) ;
	void EliminarConstrucciones(EliminarRegistro detalle);
	void ActualizarProcesoConstrucciones(ActualizarRegistro detalle) ;
        void ActualizarEstadoRegistroMasivo(ActualizaEstadoMasivo detalle);
}
