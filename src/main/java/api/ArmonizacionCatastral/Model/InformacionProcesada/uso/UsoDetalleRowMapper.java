package api.ArmonizacionCatastral.Model.InformacionProcesada.uso;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

public class UsoDetalleRowMapper  implements RowMapper<UsoDetalleResponse> {

	@Override
	public UsoDetalleResponse mapRow(ResultSet rs, int rowNum) throws SQLException {
		UsoDetalleResponse detalle = new UsoDetalleResponse();
		detalle.setIdUso(rs.getInt("iduso"));
		detalle.setCodigoUso(rs.getString("codigouso"));
 		detalle.setDescripcionUso(rs.getString("descripcionuso"));
		detalle.setEstadoProceso(rs.getString("estadoproceso"));
		detalle.setFechaRegistro(rs.getString("fecharegistro"));
		detalle.setUsuarioRegistro(rs.getString("usuarioregistro"));
		detalle.setEstado(rs.getBoolean("estado"));
		detalle.setObservaciones(rs.getString("observacion"));
 		
		return detalle;
 
		
	}
	
	
	 
	
	
}
