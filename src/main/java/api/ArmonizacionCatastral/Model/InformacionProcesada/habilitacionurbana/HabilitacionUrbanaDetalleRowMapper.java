package api.ArmonizacionCatastral.Model.InformacionProcesada.habilitacionurbana;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

public class HabilitacionUrbanaDetalleRowMapper  implements RowMapper<HabilitacionUrbanaDetalleResponse> {

	@Override
	public HabilitacionUrbanaDetalleResponse mapRow(ResultSet rs, int rowNum) throws SQLException {
		HabilitacionUrbanaDetalleResponse detalle = new HabilitacionUrbanaDetalleResponse();
		detalle.setIdHabilitacionUrbana(rs.getInt("idHabilitacionUrbana"));
		detalle.setCodigoHabilitacionUrbana(rs.getString("codigohabilitacionurbana"));
		detalle.setTipoHabilitacionUrbana(rs.getString("tipohabilitacionurbana"));
		detalle.setDescripcion(rs.getString("descripcion"));
		detalle.setEstadoProceso(rs.getString("estadoproceso"));
		detalle.setFechaRegistro(rs.getString("fecharegistro"));
		detalle.setUsuarioRegistro(rs.getString("usuarioregistro"));
		detalle.setEstado(rs.getBoolean("estado"));
		detalle.setObservaciones(rs.getString("observacion"));
		detalle.setCodigoEspecifico(rs.getString("codigoespecifico"));
		
		return detalle;
 
		
	}
	
	
	 
	
	
}
