package api.ArmonizacionCatastral.Service;

import api.ArmonizacionCatastral.Model.General.ActualizaEstadoMasivo;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import api.ArmonizacionCatastral.Model.General.ActualizarRegistro;
import api.ArmonizacionCatastral.Model.General.EliminarRegistro;
import api.ArmonizacionCatastral.Model.General.FilterID;
import api.ArmonizacionCatastral.Model.InformacionProcesada.FilterRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.construcciones.ConstruccionesRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.construcciones.ConstruccionesResponse;
import api.ArmonizacionCatastral.Repository.ConstruccionRepository;

@Service
public class ConstruccionServiceImpl implements IConstruccionService {

    @Autowired
    private ConstruccionRepository repository;

    @Override
    public List<ConstruccionesResponse> ListarConstrucciones(FilterRequest filtros) {
        String estadoProceso;
        if (filtros.getEstadoProceso() == null || filtros.getEstadoProceso() == "" || filtros.getEstadoProceso().equals("0") || filtros.getEstadoProceso().equals(0)) {
            estadoProceso = null;
        } else {
            estadoProceso = filtros.getEstadoProceso();
        }
        if (filtros.getValorBusqueda() == "" || filtros.getValorBusqueda() == null || filtros.getValorBusqueda().equals("")) {
            filtros.setValorBusqueda(null);
            System.out.println("entro a nulear");
        }
        if (filtros.getUsuarioAsignacion() == null || filtros.getUsuarioAsignacion() == "" || filtros.getUsuarioAsignacion().equals("")) {
            filtros.setUsuarioAsignacion(null);
            System.out.println("entro a nulear 2");
        }
        filtros.setEstadoProceso(estadoProceso);

        System.out.println("entro a nulear 3");
        if (filtros.getIdTipoValidacion() > 0) {
            return repository.ListarConstruccionesSA(filtros);

        } else {
            return repository.ListarConstrucciones(filtros);
        }

    }

    @Override
    public ConstruccionesResponse DetalleConstrucciones(FilterID detalle) {
        return repository.DetalleConstrucciones(detalle);
    }

    @Override
    public void ActualizarConstrucciones(ConstruccionesRequest detalle) {
        repository.ActualizarConstrucciones(detalle);

    }

    @Override
    public void EliminarConstrucciones(EliminarRegistro detalle) {
        repository.EliminarConstrucciones(detalle);

    }

    @Override
    public void ActualizarProcesoConstrucciones(ActualizarRegistro detalle) {
        repository.ActualizarProcesoConstrucciones(detalle);

    }

    @Override
    public void ActualizarEstadoRegistroMasivo(ActualizaEstadoMasivo detalle) {
        repository.ActualizarEstadoRegistroMasivo(detalle);
    }

}
