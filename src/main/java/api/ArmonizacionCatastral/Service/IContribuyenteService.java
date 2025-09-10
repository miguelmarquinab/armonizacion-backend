package api.ArmonizacionCatastral.Service;

import java.util.List;

import api.ArmonizacionCatastral.Model.CargaInformacion.ContribuyenteRequest;
import api.ArmonizacionCatastral.Model.General.ActualizaEstadoMasivo;
import api.ArmonizacionCatastral.Model.General.ActualizarRegistro;
import api.ArmonizacionCatastral.Model.General.EliminarRegistro;
import api.ArmonizacionCatastral.Model.General.FilterID;
import api.ArmonizacionCatastral.Model.InformacionProcesada.FilterRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.Contribuyente.ContribuyenteDetalleResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.Contribuyente.ContribuyenteResponse;
  
public interface IContribuyenteService {
	List<ContribuyenteResponse> ListarContribuyente(FilterRequest filterDepartamento) ;
	ContribuyenteDetalleResponse DetalleContribuyente(FilterID filtro);
        List<ContribuyenteDetalleResponse>  HistoricoContribuyente(FilterID filtro);
	void ActualizarContribuyente(ContribuyenteRequest detalle) ;
	void ElimnarContribuyente(EliminarRegistro detalle);
	void ActualizarEstadoRegistro(ActualizarRegistro detalle) ;
        void ActualizarEstadoRegistroMasivo(ActualizaEstadoMasivo detalle);
	
}
