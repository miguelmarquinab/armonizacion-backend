package api.ArmonizacionCatastral.Model.InformacionProcesada.Contribuyente;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

public class ContribuyenteRowMapper implements RowMapper<ContribuyenteResponse> {

    @Override
    public ContribuyenteResponse mapRow(ResultSet rs, int rowNum) throws SQLException {
        ContribuyenteResponse detalle = new ContribuyenteResponse();
        detalle.setIdContribuyente(rs.getInt("idcontribuyente"));
        detalle.setIdCarga(rs.getInt("idcarga"));
        detalle.setCodigoContribuyente(rs.getString("codigocontribuyente"));
        detalle.setNombres(rs.getString("nombres"));
        detalle.setApellidoPaterno(rs.getString("apellidopaterno"));
        detalle.setApellidoMaterno(rs.getString("apellidomaterno"));
        detalle.setTipoDocumento(rs.getString("tipodocumento"));
        detalle.setNumeroDocumento(rs.getString("numerodocumento"));
        detalle.setDomicilioFiscal(rs.getString("domiciliofiscal"));
        detalle.setEstadoProceso(rs.getString("estadoproceso"));
        detalle.setFechaRegistro(rs.getString("fecharegistro"));
        detalle.setUsuarioRegistro(rs.getString("usuarioregistro"));
        detalle.setEstado(rs.getBoolean("estado"));
        detalle.setTotalCarga(rs.getInt("totalcarga"));
        detalle.setObservaciones(rs.getString("observaciones"));
        detalle.setTelefono(rs.getString("telefono"));
        detalle.setCorreo(rs.getString("correo"));
        detalle.setGenero(rs.getString("genero"));
        detalle.setObservacionesReporte(rs.getString("observacionesreporte"));
        detalle.setNombreEstadoProceso(rs.getString("nombreestadoproceso"));
        detalle.setRazonSocial(rs.getString("razonsocial"));
        return detalle;
    }
}
