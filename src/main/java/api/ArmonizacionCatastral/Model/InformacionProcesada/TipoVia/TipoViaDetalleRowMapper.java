package api.ArmonizacionCatastral.Model.InformacionProcesada.TipoVia;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

public class TipoViaDetalleRowMapper implements RowMapper<TipoViaDetalleResponse>{

	@Override
	public TipoViaDetalleResponse mapRow(ResultSet rs, int rowNum) throws SQLException {
		TipoViaDetalleResponse detalle = new TipoViaDetalleResponse();
		detalle.setIdTipoViaCarga(rs.getInt("IdTipoViaCarga"));
		detalle.setIdCarga(rs.getInt("IDCarga"));
		detalle.setObservaciones(rs.getString("observacion"));
		detalle.setTipoVia(rs.getString("TipoVia"));
 		detalle.setCodigoEspecifico(rs.getString("codigoespecifico"));
		return detalle;
	}

}
