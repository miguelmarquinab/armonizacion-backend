package api.ArmonizacionCatastral.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import api.ArmonizacionCatastral.Model.CargaInformacion.ContribuyenteRequest;
import api.ArmonizacionCatastral.Model.General.ActualizaEstadoMasivo;
import api.ArmonizacionCatastral.Model.General.ActualizarRegistro;
import api.ArmonizacionCatastral.Model.General.EliminarRegistro;
import api.ArmonizacionCatastral.Model.General.FilterID;
import api.ArmonizacionCatastral.Model.InformacionProcesada.FilterRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.Contribuyente.ContribuyenteDetalleResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.Contribuyente.ContribuyenteResponse;
import api.ArmonizacionCatastral.Repository.ContribuyenteRepository;

@Service
public class ContribuyenteServiceImpl implements IContribuyenteService {

    @Autowired
    private ContribuyenteRepository repository;

    @Override
    public List<ContribuyenteResponse> ListarContribuyente(FilterRequest filtros) {
        String estadoProceso;
        if (filtros.getEstadoProceso() == null || filtros.getEstadoProceso() == "" || filtros.getEstadoProceso().equals("0") || filtros.getEstadoProceso().equals(0)) {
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
            return repository.ListarContribuyenteSA(filtros);
        } else {
            return repository.ListarContribuyente(filtros);
        }

    }

    @Override
    public ContribuyenteDetalleResponse DetalleContribuyente(FilterID filtro) {
        return repository.DetalleContribuyente(filtro);
    }

    @Override
    public void ActualizarContribuyente(ContribuyenteRequest detalle) {
        repository.ActualizarContribuyente(detalle);

    }

    @Override
    public void ElimnarContribuyente(EliminarRegistro detalle) {
        repository.EliminarContribuyente(detalle);

    }

    @Override
    public void ActualizarEstadoRegistro(ActualizarRegistro detalle) {
        repository.ActualizarEstadoRegistro(detalle);
    }

    @Override
    public List<ContribuyenteDetalleResponse> HistoricoContribuyente(FilterID filtro) {
        return repository.HistoricoContribuyente(filtro);
    }

    @Override
    public void ActualizarEstadoRegistroMasivo(ActualizaEstadoMasivo detalle) {
        repository.ActualizarEstadoRegistroMasivo(detalle);
    }

}
