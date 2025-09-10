package api.ArmonizacionCatastral.Model.InformacionProcesada.Via;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

public class ViaListaRowMapper implements RowMapper<ViaResponse> {

	@Override
	public ViaResponse mapRow(ResultSet rs, int rowNum) throws SQLException {
		ViaResponse detalle = new ViaResponse();
		detalle.setIdVia(rs.getInt("IdVia"));
		detalle.setIdCarga(rs.getInt("IDCarga"));
		detalle.setCodigoVia(rs.getString("CodigoVia"));
		detalle.setNombreVia(rs.getString("NombreVia"));
		detalle.setTipoVia(rs.getString("TipoVia"));
		detalle.setCuadra(rs.getString("Cuadra"));
		detalle.setLado(rs.getString("Lado"));
		detalle.setSector(rs.getString("Sector"));
		detalle.setManzana(rs.getString("Manzana"));
		detalle.setEstadoProceso(rs.getString("EstadoProceso"));
		detalle.setFechaRegistro(rs.getString("FechaRegistro"));
		detalle.setUsuarioRegistro(rs.getString("UsuarioRegistro"));
		detalle.setEstado(rs.getBoolean("Estado"));
		detalle.setTotalCarga(rs.getInt("TotalCarga"));
		detalle.setObservaciones(rs.getString("observaciones"));
                detalle.setDescripcionHabilitacionUrbana(rs.getString("observaciones_habilitacionurb"));
                detalle.setObservacionesReporte(rs.getString("observacionesreporte"));
                detalle.setNombreEstadoProceso(rs.getString("nombreestadoproceso"));
		return detalle;
                
                
                                                

	}

}