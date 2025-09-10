package api.ArmonizacionCatastral.Service;

import api.ArmonizacionCatastral.Model.General.ActualizaEstadoMasivo;
import java.util.List;

import api.ArmonizacionCatastral.Model.General.ActualizarRegistro;
import api.ArmonizacionCatastral.Model.General.EliminarRegistro;
import api.ArmonizacionCatastral.Model.General.FilterID;
import api.ArmonizacionCatastral.Model.InformacionProcesada.FilterRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.ObrasComplementarias.ObrasComplementariaDetalleResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.ObrasComplementarias.ObrasComplementariaRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.ObrasComplementarias.ObrasComplementariaResponse;

public interface IObrasComplementariasService {
	List<ObrasComplementariaResponse> Listar (FilterRequest filtros) ;
	ObrasComplementariaDetalleResponse DetalleRegistro(FilterID filtro);
	void ActualizarRegistro(ObrasComplementariaRequest detalle);
	void EliminarRegistro(EliminarRegistro detalle);
        void ActualizarEstadoRegistro(ActualizarRegistro detalle);
        void ActualizarEstadoRegistroMasivo(ActualizaEstadoMasivo detalle);
}
