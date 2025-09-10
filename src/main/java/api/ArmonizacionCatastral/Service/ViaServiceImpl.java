package api.ArmonizacionCatastral.Service;

import api.ArmonizacionCatastral.Model.General.ActualizaEstadoMasivo;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import api.ArmonizacionCatastral.Model.General.ActualizarRegistro;
import api.ArmonizacionCatastral.Model.General.EliminarRegistro;
import api.ArmonizacionCatastral.Model.General.FilterID;
import api.ArmonizacionCatastral.Model.InformacionProcesada.FilterRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.Via.ViaDetalleResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.Via.ViaRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.Via.ViaResponse;
import api.ArmonizacionCatastral.Repository.ViaRepository;

@Service
public class ViaServiceImpl implements IViaService {
	@Autowired
	private ViaRepository repositoryVia;
	@Override
	public List<ViaResponse> ListarVia(FilterRequest filtros) {
		String estadoProceso;
		if(filtros.getEstadoProceso() == null || filtros.getEstadoProceso().equals("0") || filtros.getEstadoProceso().equals(0)) {
			estadoProceso = null;
		}else {
			estadoProceso = filtros.getEstadoProceso();
		}
                if(filtros.getValorBusqueda() == null || filtros.getValorBusqueda() == "" || filtros.getValorBusqueda().equals("")    ){
                    filtros.setValorBusqueda(null);
                } 
                if(  filtros.getUsuarioAsignacion() == null || filtros.getUsuarioAsignacion()== "" || filtros.getUsuarioAsignacion().equals("")  ){
                    filtros.setUsuarioAsignacion(null);
                } 
		filtros.setEstadoProceso(estadoProceso);
		
		if(filtros.getIdTipoValidacion() > 0) {
			return repositoryVia.listarViaSA(filtros);
		}else {
			return repositoryVia.ListarVia(filtros);
		}
		
 	}
	@Override
	public ViaDetalleResponse DetalleVia(FilterID detalle) {
 		return repositoryVia.DetalleVia(detalle);
	}
	@Override
	public void ActualizarVia(ViaRequest detalle) {
		repositoryVia.ActualizarVia(detalle);
	}
	@Override
	public void EliminarVia(EliminarRegistro detalle) {
		repositoryVia.EliminarVia(detalle);
		
	}
	@Override
	public void ActualizarEstadoRegistro(ActualizarRegistro detalle) {
		repositoryVia.ActualizarEstadoRegistro(detalle);
	}

    @Override
    public List<ViaDetalleResponse> HistoricoVia(FilterID detalle) {
       return repositoryVia.HistoricoVia(detalle);
    }

    @Override
    public void RegistrarVia(ViaRequest detalle) {
        repositoryVia.RegistrarVia(detalle);
    }
    
    @Override
    public void ActualizarEstadoRegistroMasivo(ActualizaEstadoMasivo detalle) {
        repositoryVia.ActualizarEstadoRegistroMasivo(detalle);
    }

}
