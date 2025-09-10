package api.ArmonizacionCatastral.Model.InformacionProcesada.Via;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

public class ViaRowMapper implements RowMapper<ViaDetalleResponse> {

	@Override
	public ViaDetalleResponse mapRow(ResultSet rs, int rowNum) throws SQLException {
		ViaDetalleResponse detalle = new ViaDetalleResponse();
		detalle.setIdVia(rs.getInt("IdVia"));
                detalle.setIdCarga(rs.getInt("IdCarga"));
		detalle.setCodigoVia(rs.getString("CodigoVia"));
		detalle.setNombreVia(rs.getString("NombreVia"));
		detalle.setTipoVia(rs.getString("TipoVia"));
		detalle.setCuadra(rs.getString("Cuadra"));
		detalle.setLado(rs.getString("Lado"));
		detalle.setSector(rs.getString("Sector"));
		detalle.setManzana(rs.getString("Manzana"));
		detalle.setObservaciones(rs.getString("observaciones"));
		detalle.setCodigoEspecifico(rs.getString("codigoespecifico"));

		return detalle;
	}

}
