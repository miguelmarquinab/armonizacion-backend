package api.ArmonizacionCatastral.Model.InformacionProcesada.Via;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

public class ViaHistoricoRowMapper implements RowMapper<ViaDetalleResponse> {

	@Override
	public ViaDetalleResponse mapRow(ResultSet rs, int rowNum) throws SQLException {
		ViaDetalleResponse detalle = new ViaDetalleResponse();
 		detalle.setCodigoVia(rs.getString("codigovia"));
		detalle.setNombreVia(rs.getString("nombrevia"));
		detalle.setTipoVia(rs.getString("tipovia"));
		detalle.setCuadra(rs.getString("cuadra"));
		detalle.setLado(rs.getString("lado"));
		detalle.setSector(rs.getString("sector"));
		detalle.setManzana(rs.getString("manzana"));
                detalle.setUsuarioRegistro(rs.getString("usuregaudi"));
                detalle.setFechaRegistro(rs.getString("fecregaudi"));
                detalle.setNombreAccion(rs.getString("accion"));
 
		return detalle;
	}

}
