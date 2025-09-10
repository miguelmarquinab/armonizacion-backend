package api.ArmonizacionCatastral.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import api.ArmonizacionCatastral.Model.CargaInformacion.CargaInformacion;
import api.ArmonizacionCatastral.Model.CargaInformacion.CargaInformacionFilter;
import api.ArmonizacionCatastral.Repository.CargaInformacionRepository;

@Service
public class CargaInformacionServiceImpl implements ICargaInformacionService{
	
	@Autowired
	private CargaInformacionRepository cargaInformacionRepository;
	
	@Override
	public void cargarArchivo(int idCarga ,int idDistrito, String idTipoCarga, String comentario, String usuarioRegistro,
									  String archivoAdjuntando) {
		cargaInformacionRepository.cargarArchivo(idCarga , idDistrito, idTipoCarga, comentario, usuarioRegistro,  archivoAdjuntando);
		
	}

	@Override
	public List<CargaInformacion> listarCargaInformacionDistrito(CargaInformacionFilter filtrosCondicion) {
		return cargaInformacionRepository.listarCargaInformacionDistrito(filtrosCondicion);
	}

	@Override
	public String VerificarCarga(Integer idDistrito ,Integer idCarga, String idTipoArchivo) {
		return cargaInformacionRepository.VerificarCarga(idDistrito ,idCarga, idTipoArchivo);
	}

	 

	@Override
	public Integer ObtenerIDCarga(int idCarga, int idDistrito, String comentario, String usuarioRegistro) {
		return cargaInformacionRepository.ObtenerIDCarga(idCarga, idDistrito, comentario, usuarioRegistro);
	}

}
