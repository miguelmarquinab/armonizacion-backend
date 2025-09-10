package api.ArmonizacionCatastral.Model.InformacionProcesada.habilitacionurbana;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

 
public class HabilitacionUrbanaRowMapper  implements RowMapper<HabilitacionUrbanaResponse> {

	@Override
	public HabilitacionUrbanaResponse mapRow(ResultSet rs, int rowNum) throws SQLException {
		HabilitacionUrbanaResponse detalle = new HabilitacionUrbanaResponse();
		detalle.setIdHabilitacionUrbana(rs.getInt("idHabilitacionUrbana"));
		detalle.setIdCarga(rs.getInt("idCarga"));
		detalle.setCodigoHabilitacionUrbana(rs.getString("codigohabilitacionurbana"));
		detalle.setTipoHabilitacionUrbana(rs.getString("tipohabilitacionurbana"));
		detalle.setDescripcion(rs.getString("descripcion"));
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
