package api.ArmonizacionCatastral.Service;

import api.ArmonizacionCatastral.Model.General.ActualizaEstadoMasivo;
import java.util.List;

import api.ArmonizacionCatastral.Model.General.ActualizarRegistro;
import api.ArmonizacionCatastral.Model.General.EliminarRegistro;
import api.ArmonizacionCatastral.Model.General.FilterID;
import api.ArmonizacionCatastral.Model.InformacionProcesada.FilterRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.TipoDocumentoIdentidad.TipoDocumentoIdentidadDetalleResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.TipoDocumentoIdentidad.TipoDocumentoIdentidadRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.TipoDocumentoIdentidad.TipoDocumentoIdentidadResponse;

public interface ITipoDocumentoIdentidadService {
	List<TipoDocumentoIdentidadResponse> ListarTipoDocumentoIdentidad(FilterRequest filterDepartamento) ;
	TipoDocumentoIdentidadDetalleResponse DetalleTipoDocumentoIdentidad(FilterID filtro);
	void ActualizarTipoDocumentoIdentidad(TipoDocumentoIdentidadRequest detalle) ;
	void EliminarTipoDocumentoIdentidad(EliminarRegistro detalle);
	void ActualizarEstadoRegistro(ActualizarRegistro detalle) ;
        void ActualizarEstadoRegistroMasivo(ActualizaEstadoMasivo detalle);
}
