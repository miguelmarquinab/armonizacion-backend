package api.ArmonizacionCatastral.Model.InformacionProcesada.construcciones;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

public class ConstruccionesDetalleRowMapper  implements RowMapper<ConstruccionesResponse> {

	@Override
	public ConstruccionesResponse mapRow(ResultSet rs, int rowNum) throws SQLException {
		ConstruccionesResponse detalle = new ConstruccionesResponse();
		detalle.setIdConstruccion(rs.getInt("idconstruccion"));
		detalle.setIdCarga(rs.getInt("idcarga"));
		detalle.setCodigoContribuyente(rs.getString("codigocontribuyente"));
		detalle.setCodigoPredio(rs.getString("codigopredio"));
		detalle.setNivel(rs.getString("nivel"));
		detalle.setAnioConstruccion(rs.getString("anioconstruccion"));
		detalle.setClasificacion(rs.getString("clasificacion"));
		detalle.setMaterialPredominante(rs.getString("materialpredominante"));
		detalle.setEstadoConservacion(rs.getString("estadoconservacion"));
		detalle.setCategoriaMurosColumnas(rs.getString("categoriamuroscolumnas"));
		detalle.setCategoriaTechos(rs.getString("categoriatechos"));
		detalle.setCategoriaPisos(rs.getString("categoriapisos"));
		detalle.setCategoriaPuertasVentanas(rs.getString("categoriapuertasventanas"));
		detalle.setCategoriaRevestimientos(rs.getString("categoriarevestimientos"));
		detalle.setCategoriaBanios(rs.getString("categoriabanios"));
		detalle.setCategoriaInstalaciones(rs.getString("categoriainstalaciones"));
		detalle.setAreaConstruidaPropia(rs.getString("areaconstruidapropia"));
		detalle.setAreaConstruidaComun(rs.getString("areaconstruidacomun"));
		detalle.setValorUnitario(rs.getString("valorunitario"));
		detalle.setValorIncremento(rs.getString("valorincremento"));
		detalle.setPorcentajeDepreciacion(rs.getString("porcentajedepreciacion"));
		detalle.setValorTotalNivel(rs.getString("valortotalnivel"));
		detalle.setPorcentajeAreaComun(rs.getString("porcentajeareacomun"));
		detalle.setObservaciones(rs.getString("observaciones"));
		detalle.setFechaRegistro(rs.getString("fecharegistro"));
		detalle.setUsuarioRegistro(rs.getString("usuarioregistro"));
		detalle.setEstado(rs.getBoolean("estado"));
		detalle.setEstadoProceso(rs.getString("estadoproceso"));
 
        
        
		return detalle;
		
		 
		
		
	}

}
