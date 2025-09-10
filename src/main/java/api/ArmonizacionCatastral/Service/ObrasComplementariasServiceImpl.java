package api.ArmonizacionCatastral.Service;

import api.ArmonizacionCatastral.Model.General.ActualizaEstadoMasivo;
import api.ArmonizacionCatastral.Model.General.ActualizarRegistro;
import api.ArmonizacionCatastral.Model.General.EliminarRegistro;
import api.ArmonizacionCatastral.Model.General.FilterID;
import api.ArmonizacionCatastral.Model.InformacionProcesada.FilterRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.ObrasComplementarias.ObrasComplementariaDetalleResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.ObrasComplementarias.ObrasComplementariaRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.ObrasComplementarias.ObrasComplementariaResponse;
import api.ArmonizacionCatastral.Repository.ObrasComplementariasRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ObrasComplementariasServiceImpl implements IObrasComplementariasService {

    @Autowired
    private ObrasComplementariasRepository repository;

    @Override
    public List<ObrasComplementariaResponse> Listar(FilterRequest filtros) {
        String estadoProceso;
        if (filtros.getEstadoProceso() == null || filtros.getEstadoProceso().equals("0") || filtros.getEstadoProceso().equals(0)) {
            estadoProceso = null;
        } else {
            estadoProceso = filtros.getEstadoProceso();
        }
        filtros.setEstadoProceso(estadoProceso);
        System.out.println("getValorBusqueda " +filtros.getValorBusqueda());
        if(filtros.getValorBusqueda()=="" || 
           filtros.getValorBusqueda()== null  || 
           filtros.getValorBusqueda().equals("")){
            System.out.println("ENTRO ASIGNARLE EL VALOR");
           filtros.setValorBusqueda(null);
    }
 
        if (filtros.getIdTipoValidacion() > 0) {
            return repository.ListarSA(filtros);
        } else {
            return repository.Listar(filtros);
        }

    }

    @Override
    public ObrasComplementariaDetalleResponse DetalleRegistro(FilterID filtro) {
        return repository.DetalleRegistro(filtro);
    }

    @Override
    public void ActualizarRegistro(ObrasComplementariaRequest detalle) {
        repository.ActualizarRegistro(detalle);
    }

    @Override
    public void EliminarRegistro(EliminarRegistro detalle) {
        repository.EliminarRegistro(detalle);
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
