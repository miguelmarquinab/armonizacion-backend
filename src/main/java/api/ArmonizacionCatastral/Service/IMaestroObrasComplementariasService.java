package api.ArmonizacionCatastral.Service;

import api.ArmonizacionCatastral.Model.General.ActualizaEstadoMasivo;
import java.util.List;

import api.ArmonizacionCatastral.Model.General.ActualizarRegistro;
import api.ArmonizacionCatastral.Model.General.EliminarRegistro;
import api.ArmonizacionCatastral.Model.General.FilterID;
import api.ArmonizacionCatastral.Model.InformacionProcesada.FilterRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.MaestroObrasComplementarias.MaestroObrasComplementariasGeneralResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.MaestroObrasComplementarias.MaestroObrasComplementariasRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.MaestroObrasComplementarias.MaestroObrasComplementariasResponse;

public interface IMaestroObrasComplementariasService {
	List<MaestroObrasComplementariasGeneralResponse> Listar(FilterRequest filtros) ;
	MaestroObrasComplementariasResponse DetalleRegistro (FilterID filtro);
	void ActualizarRegistro(MaestroObrasComplementariasRequest detalle);
	void EliminarRegistro(EliminarRegistro detalle);
        void  ActualizarEstadoRegistro(ActualizarRegistro detalle);
        void ActualizarEstadoRegistroMasivo(ActualizaEstadoMasivo detalle);
}
