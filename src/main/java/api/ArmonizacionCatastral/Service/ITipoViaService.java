package api.ArmonizacionCatastral.Service;

import api.ArmonizacionCatastral.Model.General.ActualizaEstadoMasivo;
import java.util.List;

import api.ArmonizacionCatastral.Model.General.ActualizarRegistro;
import api.ArmonizacionCatastral.Model.General.EliminarRegistro;
import api.ArmonizacionCatastral.Model.General.FilterID;
import api.ArmonizacionCatastral.Model.InformacionProcesada.FilterRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.TipoVia.TipoViaDetalleResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.TipoVia.TipoViaRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.TipoVia.TipoViaResponse;

public interface ITipoViaService {

    List<TipoViaResponse> ListarTipoVia(FilterRequest filterDepartamento);

    TipoViaDetalleResponse DetalleTipoVia(FilterID filtro);

    void ActualizarTipoVia(TipoViaRequest detalle);

    void EliminarTipoVia(EliminarRegistro detalle);

    void ActualizarEstadoRegistro(ActualizarRegistro detalle);

    void ActualizarEstadoRegistroMasivo(ActualizaEstadoMasivo detalle);

}
