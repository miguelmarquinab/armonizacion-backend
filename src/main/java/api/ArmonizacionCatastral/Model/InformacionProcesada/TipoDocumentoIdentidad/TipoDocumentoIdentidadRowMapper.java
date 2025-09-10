package api.ArmonizacionCatastral.Model.InformacionProcesada.TipoDocumentoIdentidad;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

 
public class TipoDocumentoIdentidadRowMapper  implements RowMapper<TipoDocumentoIdentidadResponse> {

	@Override
	public TipoDocumentoIdentidadResponse mapRow(ResultSet rs, int rowNum) throws SQLException {
		TipoDocumentoIdentidadResponse detalle = new TipoDocumentoIdentidadResponse();
		detalle.setIdTipodocCarga(rs.getInt("idtipodoccarga"));
		detalle.setIdCarga(rs.getInt("idcarga"));
		detalle.setTipoDocumento(rs.getString("tipodocumento"));
		detalle.setEstadoProceso(rs.getString("estadoproceso"));
		detalle.setFechaRegistro(rs.getString("fecharegistro"));
		detalle.setUsuarioRegistro(rs.getString("usuarioregistro"));
		detalle.setEstado(rs.getBoolean("estado"));
		detalle.setObservaciones(rs.getString("observaciones"));
		detalle.setTotalCarga(rs.getInt("totalcarga"));
                detalle.setObservacionesReporte(rs.getString("observacionesreporte"));
                detalle.setNombreEstadoProceso(rs.getString("nombreestadoproceso"));
 
		return detalle;
 
		
	}
	
	
	 
	
	
}
