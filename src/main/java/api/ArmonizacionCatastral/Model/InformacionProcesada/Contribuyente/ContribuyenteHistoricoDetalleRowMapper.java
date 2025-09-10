package api.ArmonizacionCatastral.Model.InformacionProcesada.Contribuyente;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

public class ContribuyenteHistoricoDetalleRowMapper implements RowMapper<ContribuyenteDetalleResponse> {

	@Override
	public ContribuyenteDetalleResponse mapRow(ResultSet rs, int rowNum) throws SQLException {
		ContribuyenteDetalleResponse detalle = new ContribuyenteDetalleResponse();
 		detalle.setCodigoContribuyente(rs.getString("codigocontribuyente"));
		detalle.setNombres(rs.getString("nombres"));
		detalle.setApellidoPaterno(rs.getString("apellidopaterno"));
		detalle.setApellidoMaterno(rs.getString("apellidomaterno"));
		detalle.setTipoDocumento(rs.getString("tipodocumento"));
		detalle.setNumeroDocumento(rs.getString("numerodocumento"));
		detalle.setDomicilioFiscal(rs.getString("domiciliofiscal"));
                detalle.setUsuarioRegistro(rs.getString("usuregaudi"));
                detalle.setFechaRegistro(rs.getString("fecregaudi"));
                detalle.setNombreAccion(rs.getString("accion"));
                detalle.setRazonSocial(rs.getString("razonsocial"));
		return detalle;
	}
}