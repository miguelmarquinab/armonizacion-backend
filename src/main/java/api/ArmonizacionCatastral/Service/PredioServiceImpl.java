package api.ArmonizacionCatastral.Service;

import api.ArmonizacionCatastral.Model.General.ActualizaEstadoMasivo;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import api.ArmonizacionCatastral.Model.General.ActualizarRegistro;
import api.ArmonizacionCatastral.Model.General.EliminarRegistro;
import api.ArmonizacionCatastral.Model.General.FilterID;
import api.ArmonizacionCatastral.Model.InformacionProcesada.FilterRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.predio.PredioDetalleResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.predio.PredioRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.predio.PredioResponse;
import api.ArmonizacionCatastral.Repository.PredioRepository;

@Service
public class PredioServiceImpl implements IPredioService {

    @Autowired
    private PredioRepository repository;

    @Override
    public List<PredioResponse> ListarPredio(FilterRequest filtros) {
        String estadoProceso;
        if (filtros.getEstadoProceso() == null || filtros.getEstadoProceso().equals("0") || filtros.getEstadoProceso().equals(0)) {
            estadoProceso = null;
        } else {
            estadoProceso = filtros.getEstadoProceso();
        }
        if (filtros.getValorBusqueda() == null || filtros.getValorBusqueda() == "" || filtros.getValorBusqueda().equals("")) {
            filtros.setValorBusqueda(null);
        }
        if (filtros.getUsuarioAsignacion() == null || filtros.getUsuarioAsignacion() == "" || filtros.getUsuarioAsignacion().equals("")) {
            filtros.setUsuarioAsignacion(null);
        }
        filtros.setEstadoProceso(estadoProceso);

        if (filtros.getIdTipoValidacion() > 0) {
            return repository.ListarPredioSA(filtros);
        } else {
            return repository.ListarPredio(filtros);
        }
    }

    @Override
    public PredioDetalleResponse DetallePredio(FilterID detalle) {
        return repository.DetallePredio(detalle);
    }

    @Override
    public void ActualizarPredio(PredioRequest detalle) {
        repository.ActualizarPredio(detalle);

    }

    @Override
    public void EliminarPredio(EliminarRegistro detalle) {
        repository.EliminarPredio(detalle);
    }

    @Override
    public void ActualizarEstadoRegistro(ActualizarRegistro detalle) {
        repository.ActualizarEstadoRegistro(detalle);
    }

    @Override
    public List<PredioDetalleResponse> HistoricoPredio(FilterID detalle) {
        return repository.HistoricoPredio(detalle);
    }

    @Override
    public void ActualizarEstadoRegistroMasivo(ActualizaEstadoMasivo detalle) {
        repository.ActualizarEstadoRegistroMasivo(detalle);
    }

}
