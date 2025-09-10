package api.ArmonizacionCatastral.Service;

import api.ArmonizacionCatastral.Model.General.ActualizaEstadoMasivo;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import api.ArmonizacionCatastral.Model.General.ActualizarRegistro;
import api.ArmonizacionCatastral.Model.General.EliminarRegistro;
import api.ArmonizacionCatastral.Model.General.FilterID;
import api.ArmonizacionCatastral.Model.InformacionProcesada.FilterRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.habilitacionurbana.HabilitacionUrbanaDetalleResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.habilitacionurbana.HabilitacionUrbanaRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.habilitacionurbana.HabilitacionUrbanaResponse;
import api.ArmonizacionCatastral.Repository.HabilitacionUrbanaRepository;

@Service
public class HabilitacionUrbanaServiceImpl implements IHabilitacionUrbanaService {

    @Autowired
    private HabilitacionUrbanaRepository repository;

    @Override
    public List<HabilitacionUrbanaResponse> ListarHabilitacionUrbana(FilterRequest filtros) {
        String estadoProceso;
        if (filtros.getEstadoProceso() == null || filtros.getEstadoProceso().equals("0") || filtros.getEstadoProceso().equals(0)) {
            estadoProceso = null;
        } else {
            estadoProceso = filtros.getEstadoProceso();
        }
        filtros.setEstadoProceso(estadoProceso);

        if (filtros.getIdTipoValidacion() > 0) {
            return repository.ListarHabilitacionUrbanaSA(filtros);
        } else {
            return repository.ListarHabilitacionUrbana(filtros);
        }
    }

    @Override
    public HabilitacionUrbanaDetalleResponse DetalleHabilitacionUrbana(FilterID filtro) {
        return repository.DetalleHabilitacionUrbana(filtro);
    }

    @Override
    public void ActualizarHabilitacionUrbana(HabilitacionUrbanaRequest detalle) {
        repository.ActualizarHabilitacionUrbana(detalle);

    }

    @Override
    public void EliminarHabilitacionUrbana(EliminarRegistro detalle) {
        repository.EliminarHabilitacionUrbana(detalle);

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
