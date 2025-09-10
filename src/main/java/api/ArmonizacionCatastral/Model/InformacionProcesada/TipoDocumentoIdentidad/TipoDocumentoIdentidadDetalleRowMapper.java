package api.ArmonizacionCatastral.Model.InformacionProcesada.TipoDocumentoIdentidad;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

public class TipoDocumentoIdentidadDetalleRowMapper  implements RowMapper<TipoDocumentoIdentidadDetalleResponse>{

	@Override
	public TipoDocumentoIdentidadDetalleResponse mapRow(ResultSet rs, int rowNum) throws SQLException {
		TipoDocumentoIdentidadDetalleResponse detalle = new TipoDocumentoIdentidadDetalleResponse();
		detalle.setIdTipodocCarga(rs.getInt("idtipodoccarga"));
		detalle.setIdCarga(rs.getInt("idcarga"));
		detalle.setTipoDocumento(rs.getString("tipodocumento"));
		detalle.setCodigoEspecifico(rs.getString("codigoespecifico"));
		detalle.setObservaciones(rs.getString("observacion"));
 		return detalle;
	}

}
