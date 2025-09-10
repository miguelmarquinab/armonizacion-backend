package api.ArmonizacionCatastral.Model.InformacionProcesada.Contribuyente;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

public class ContribuyenteDetalleRowMapper implements RowMapper<ContribuyenteDetalleResponse> {

	@Override
	public ContribuyenteDetalleResponse mapRow(ResultSet rs, int rowNum) throws SQLException {
		ContribuyenteDetalleResponse detalle = new ContribuyenteDetalleResponse();
		detalle.setIdContribuyente(rs.getInt("idcontribuyente"));
		detalle.setObservaciones(rs.getString("observaciones"));
		detalle.setCodigoContribuyente(rs.getString("codigocontribuyente"));
		detalle.setNombres(rs.getString("nombres"));
		detalle.setApellidoPaterno(rs.getString("apellidopaterno"));
		detalle.setApellidoMaterno(rs.getString("apellidomaterno"));
		detalle.setTipoDocumento(rs.getString("tipodocumento"));
		detalle.setNumeroDocumento(rs.getString("numerodocumento"));
		detalle.setDomicilioFiscal(rs.getString("domiciliofiscal"));
		detalle.setCodigoEspecifico(rs.getString("codigoespecifico"));
                detalle.setTelefono(rs.getString("telefono"));
                detalle.setCorreo(rs.getString("correo"));
                detalle.setGenero(rs.getString("genero"));
                detalle.setRazonSocial(rs.getString("razonsocial"));
		return detalle;
	}
}