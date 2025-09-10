package api.ArmonizacionCatastral.Service;

import api.ArmonizacionCatastral.Model.General.ActualizaEstadoMasivo;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import api.ArmonizacionCatastral.Model.General.ActualizarRegistro;
import api.ArmonizacionCatastral.Model.General.EliminarRegistro;
import api.ArmonizacionCatastral.Model.General.FilterID;
import api.ArmonizacionCatastral.Model.InformacionProcesada.FilterRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.TipoVia.TipoViaDetalleResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.TipoVia.TipoViaRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.TipoVia.TipoViaResponse;
import api.ArmonizacionCatastral.Repository.TipoViaRepository;

@Service
public class TipoViaServiceImpl implements ITipoViaService {

    @Autowired
    public TipoViaRepository repositoryTipoVia;
    
    @Override
    public List<TipoViaResponse> ListarTipoVia(FilterRequest filtros) {
        String estadoProceso;
        if (filtros.getEstadoProceso() == null || filtros.getEstadoProceso().equals("0") || filtros.getEstadoProceso().equals(0)) {
            estadoProceso = null;
        } else {
            estadoProceso = filtros.getEstadoProceso();
        }
        filtros.setEstadoProceso(estadoProceso);
        
        if (filtros.getIdTipoValidacion() > 0) {
            return repositoryTipoVia.listarTipoViaSA(filtros);
        } else {
            return repositoryTipoVia.listarTipoVia(filtros);
        }
        
    }
    
    @Override
    public TipoViaDetalleResponse DetalleTipoVia(FilterID filtro) {
        // TODO Auto-generated method stub
        return repositoryTipoVia.DetalleTipoVia(filtro);
    }
    
    @Override
    public void ActualizarTipoVia(TipoViaRequest detalle) {
        repositoryTipoVia.ActualizarTipoVia(detalle);
    }
    
    @Override
    public void EliminarTipoVia(EliminarRegistro detalle) {
        repositoryTipoVia.EliminarTipoVia(detalle);
    }
    
    @Override
    public void ActualizarEstadoRegistro(ActualizarRegistro detalle) {
        repositoryTipoVia.ActualizarEstadoRegistro(detalle);
        
    }
    
    @Override
    public void ActualizarEstadoRegistroMasivo(ActualizaEstadoMasivo detalle) {
        repositoryTipoVia.ActualizarEstadoRegistroMasivo(detalle);
    }
    
}
