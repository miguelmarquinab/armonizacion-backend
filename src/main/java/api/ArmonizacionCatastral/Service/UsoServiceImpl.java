package api.ArmonizacionCatastral.Service;

import api.ArmonizacionCatastral.Model.General.ActualizaEstadoMasivo;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import api.ArmonizacionCatastral.Model.General.ActualizarRegistro;
import api.ArmonizacionCatastral.Model.General.EliminarRegistro;
import api.ArmonizacionCatastral.Model.General.FilterID;
import api.ArmonizacionCatastral.Model.InformacionProcesada.FilterRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.uso.UsoDetalleResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.uso.UsoRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.uso.UsoResponse;
import api.ArmonizacionCatastral.Repository.UsoRepository;

@Service
public class UsoServiceImpl implements IUsoService {

    @Autowired
    private UsoRepository repository;

    @Override
    public List<UsoResponse> ListarUso(FilterRequest filtros) {
        String estadoProceso;
        if (filtros.getEstadoProceso() == null || filtros.getEstadoProceso() == "" || filtros.getEstadoProceso().equals("0") || filtros.getEstadoProceso().equals(0)) {
            estadoProceso = null;
        } else {
            estadoProceso = filtros.getEstadoProceso();
        }
        filtros.setEstadoProceso(estadoProceso);

        if (filtros.getIdTipoValidacion() > 0) {
            return repository.ListarUsoSA(filtros);
        } else {
            return repository.ListarUso(filtros);
        }
    }

    @Override
    public UsoDetalleResponse DetalleUso(FilterID filtro) {
        // TODO Auto-generated method stub
        return repository.DetalleUso(filtro);
    }

    @Override
    public void ActualizarUso(UsoRequest detalle) {
        repository.ActualizarUso(detalle);

    }

    @Override
    public void EliminarUso(EliminarRegistro detalle) {
        repository.EliminarUso(detalle);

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
