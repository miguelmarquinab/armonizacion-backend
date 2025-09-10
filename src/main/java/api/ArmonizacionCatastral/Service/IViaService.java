package api.ArmonizacionCatastral.Service;

import api.ArmonizacionCatastral.Model.General.ActualizaEstadoMasivo;
import java.util.List;

import api.ArmonizacionCatastral.Model.General.ActualizarRegistro;
import api.ArmonizacionCatastral.Model.General.EliminarRegistro;
import api.ArmonizacionCatastral.Model.General.FilterID;
import api.ArmonizacionCatastral.Model.InformacionProcesada.FilterRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.Via.ViaDetalleResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.Via.ViaRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.Via.ViaResponse;

public interface IViaService {
	List<ViaResponse> ListarVia(FilterRequest filterDepartamento) ;
	ViaDetalleResponse DetalleVia(FilterID detalle) ;
        List<ViaDetalleResponse> HistoricoVia(FilterID detalle) ;
	void ActualizarVia(ViaRequest detalle) ;
        void RegistrarVia(ViaRequest detalle) ;
	void EliminarVia(EliminarRegistro detalle);
	void ActualizarEstadoRegistro(ActualizarRegistro detalle) ;
        void ActualizarEstadoRegistroMasivo(ActualizaEstadoMasivo detalle);
}
