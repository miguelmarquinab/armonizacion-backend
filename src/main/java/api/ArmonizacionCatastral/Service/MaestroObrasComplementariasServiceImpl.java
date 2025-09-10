package api.ArmonizacionCatastral.Service;

import api.ArmonizacionCatastral.Model.General.ActualizaEstadoMasivo;
import api.ArmonizacionCatastral.Model.General.FilterID;
import api.ArmonizacionCatastral.Model.InformacionProcesada.FilterRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.MaestroObrasComplementarias.MaestroObrasComplementariasGeneralResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.MaestroObrasComplementarias.MaestroObrasComplementariasRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.MaestroObrasComplementarias.MaestroObrasComplementariasResponse;
import api.ArmonizacionCatastral.Repository.ObrasComplementariasMaestroRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MaestroObrasComplementariasServiceImpl implements IMaestroObrasComplementariasService {

    @Autowired
    private ObrasComplementariasMaestroRepository repository;

    @Override
    public List<MaestroObrasComplementariasGeneralResponse> Listar(FilterRequest filtros) {
        String estadoProceso;
        if (filtros.getEstadoProceso() == null || filtros.getEstadoProceso().equals("0") || filtros.getEstadoProceso().equals(0)) {
            estadoProceso = null;
        } else {
            estadoProceso = filtros.getEstadoProceso();
        }
        filtros.setEstadoProceso(estadoProceso);

        if (filtros.getIdTipoValidacion() > 0) {
            return repository.ListarSA(filtros);
        } else {
            return repository.Listar(filtros);
        }
    }

    @Override
    public MaestroObrasComplementariasResponse DetalleRegistro(FilterID filtro) {
        return repository.DetalleRegistro(filtro);
    }

    @Override
    public void ActualizarRegistro(MaestroObrasComplementariasRequest detalle) {
        repository.ActualizarRegistro(detalle);
    }

    @Override
    public void EliminarRegistro(api.ArmonizacionCatastral.Model.General.EliminarRegistro detalle) {
        repository.EliminarRegistro(detalle);
    }

    @Override
    public void ActualizarEstadoRegistro(api.ArmonizacionCatastral.Model.General.ActualizarRegistro detalle) {
        repository.ActualizarEstadoRegistro(detalle);
    }

    @Override
    public void ActualizarEstadoRegistroMasivo(ActualizaEstadoMasivo detalle) {
        repository.ActualizarEstadoRegistroMasivo(detalle);
    }

}
