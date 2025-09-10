package api.ArmonizacionCatastral.Service;

import api.ArmonizacionCatastral.Model.General.ActualizaEstadoMasivo;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import api.ArmonizacionCatastral.Model.General.ActualizarRegistro;
import api.ArmonizacionCatastral.Model.General.EliminarRegistro;
import api.ArmonizacionCatastral.Model.General.FilterID;
import api.ArmonizacionCatastral.Model.InformacionProcesada.FilterRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.TipoDocumentoIdentidad.TipoDocumentoIdentidadDetalleResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.TipoDocumentoIdentidad.TipoDocumentoIdentidadRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.TipoDocumentoIdentidad.TipoDocumentoIdentidadResponse;
import api.ArmonizacionCatastral.Repository.TipoDocumentoIdentidadRepository;

@Service
public class TipoDocumentoIdentidadServiceImpl implements ITipoDocumentoIdentidadService {

    @Autowired
    private TipoDocumentoIdentidadRepository repository;

    @Override
    public List<TipoDocumentoIdentidadResponse> ListarTipoDocumentoIdentidad(FilterRequest filter) {
        String estadoProceso;
        if (filter.getEstadoProceso() == null || filter.getEstadoProceso().equals("0") || filter.getEstadoProceso().equals(0)) {
            estadoProceso = null;
        } else {
            estadoProceso = filter.getEstadoProceso();
        }
        filter.setEstadoProceso(estadoProceso);

        if (filter.getIdTipoValidacion() > 0) {
            return repository.ListarTipoDocumentoIdentidadSA(filter);
        } else {
            return repository.ListarTipoDocumentoIdentidad(filter);
        }

    }

    @Override
    public TipoDocumentoIdentidadDetalleResponse DetalleTipoDocumentoIdentidad(FilterID filtro) {
        return repository.DetalleTipoDocumentoIdentidad(filtro);
    }

    @Override
    public void ActualizarTipoDocumentoIdentidad(TipoDocumentoIdentidadRequest detalle) {
        repository.ActualizarTipoDocumentoIdentidad(detalle);
    }

    @Override
    public void EliminarTipoDocumentoIdentidad(EliminarRegistro detalle) {
        repository.EliminarTipoDocumentoIdentidad(detalle);
    }

    @Override
    public void ActualizarEstadoRegistro(ActualizarRegistro detalle) {
        repository.ActualizarEstadoRegistro(detalle);

    }

    @Override
    public void ActualizarEstadoRegistroMasivo(ActualizaEstadoMasivo detalle) {
        repository.ActualizarEstadoRegistroMasivo(detalle);
    }

}
