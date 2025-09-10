package api.ArmonizacionCatastral.Model.InformacionProcesada.uso;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

 
public class UsoRowMapper  implements RowMapper<UsoResponse> {

	@Override
	public UsoResponse mapRow(ResultSet rs, int rowNum) throws SQLException {
		UsoResponse detalle = new UsoResponse();
		detalle.setIdUso(rs.getInt("iduso"));
		detalle.setIdCarga(rs.getInt("idCarga"));
		detalle.setCodigoUso(rs.getString("codigouso"));
 		detalle.setDescripcionUso(rs.getString("descripcionuso"));
		detalle.setEstadoProceso(rs.getString("estadoproceso"));
		detalle.setFechaRegistro(rs.getString("fecharegistro"));
		detalle.setUsuarioRegistro(rs.getString("usuarioregistro"));
		detalle.setEstado(rs.getBoolean("estado"));
		detalle.setObservaciones(rs.getString("observaciones"));
		detalle.setTotalCarga(rs.getInt("totalcarga"));
		
		return detalle;
 
		
	}
	
	
	 
	
	
}
