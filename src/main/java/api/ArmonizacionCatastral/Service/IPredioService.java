package api.ArmonizacionCatastral.Service;

import api.ArmonizacionCatastral.Model.General.ActualizaEstadoMasivo;
import java.util.List;

import api.ArmonizacionCatastral.Model.General.ActualizarRegistro;
import api.ArmonizacionCatastral.Model.General.EliminarRegistro;
import api.ArmonizacionCatastral.Model.General.FilterID;
import api.ArmonizacionCatastral.Model.InformacionProcesada.FilterRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.predio.PredioDetalleResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.predio.PredioRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.predio.PredioResponse;

public interface IPredioService {
	List<PredioResponse> ListarPredio(FilterRequest filterDepartamento) ;
	PredioDetalleResponse DetallePredio(FilterID detalle) ;
	void ActualizarPredio(PredioRequest detalle) ;
	void EliminarPredio(EliminarRegistro detalle);
	void ActualizarEstadoRegistro(ActualizarRegistro detalle) ;
        List<PredioDetalleResponse> HistoricoPredio(FilterID detalle) ;
        void ActualizarEstadoRegistroMasivo(ActualizaEstadoMasivo detalle);
         
}
