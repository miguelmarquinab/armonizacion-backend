package api.ArmonizacionCatastral.Model.InformacionProcesada.TipoVia;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

public class TipoViaRowMapper implements RowMapper<TipoViaResponse> {

    @Override
    public TipoViaResponse mapRow(ResultSet rs, int rowNum) throws SQLException {
        TipoViaResponse detalle = new TipoViaResponse();
        detalle.setIdTipoViaCarga(rs.getInt("idtipoviacarga"));
        detalle.setIdCarga(rs.getInt("idcarga"));
        detalle.setTipoVia(rs.getString("tipovia"));
        detalle.setEstadoProceso(rs.getString("estadoproceso"));
        detalle.setFechaRegistro(rs.getString("fecharegistro"));
        detalle.setUsuarioRegistro(rs.getString("usuarioregistro"));
        detalle.setEstado(rs.getBoolean("estado"));
        detalle.setObservaciones(rs.getString("observaciones"));
        detalle.setObservacionesReporte(rs.getString("observacionesreporte"));
        detalle.setTotalCarga(rs.getInt("totalcarga"));
        detalle.setNombreEstadoProceso(rs.getString("nombreestadoproceso"));
         return detalle;
    }

}
