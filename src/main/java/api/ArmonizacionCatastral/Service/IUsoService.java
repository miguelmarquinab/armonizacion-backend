package api.ArmonizacionCatastral.Service;

import api.ArmonizacionCatastral.Model.General.ActualizaEstadoMasivo;
import java.util.List;

import api.ArmonizacionCatastral.Model.General.ActualizarRegistro;
import api.ArmonizacionCatastral.Model.General.EliminarRegistro;
import api.ArmonizacionCatastral.Model.General.FilterID;
import api.ArmonizacionCatastral.Model.InformacionProcesada.FilterRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.uso.UsoDetalleResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.uso.UsoRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.uso.UsoResponse;

public interface IUsoService {
	List<UsoResponse> ListarUso(FilterRequest filterDepartamento) ;
	UsoDetalleResponse DetalleUso(FilterID filtro);
	void ActualizarUso(UsoRequest detalle) ;
	void EliminarUso(EliminarRegistro detalle);
	void ActualizarEstadoRegistro(ActualizarRegistro detalle) ;
        void ActualizarEstadoRegistroMasivo(ActualizaEstadoMasivo detalle);

}
