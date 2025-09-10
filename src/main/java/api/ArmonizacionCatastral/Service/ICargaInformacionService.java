package api.ArmonizacionCatastral.Service;

import java.util.List;

import api.ArmonizacionCatastral.Model.CargaInformacion.CargaInformacion;
import api.ArmonizacionCatastral.Model.CargaInformacion.CargaInformacionFilter;

public interface ICargaInformacionService {
	
 
	void cargarArchivo (int idCarga ,
						int idDistrito , 
						String idTipoCarga , 
						String comentario , 
						String usuarioRegistro,
						String archivoAdjuntando);
	List<CargaInformacion> listarCargaInformacionDistrito(CargaInformacionFilter filtrosCondicion);
	String VerificarCarga(Integer idDistrito ,Integer idCarga,String idTipoArchivo);
	Integer ObtenerIDCarga(int idCarga ,int idDistrito,   String comentario, String usuarioRegistro);
 } 
