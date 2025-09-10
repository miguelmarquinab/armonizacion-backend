package api.ArmonizacionCatastral.Model.InformacionProcesada;

import java.sql.ResultSet;
import java.sql.SQLException;
import org.springframework.jdbc.core.RowMapper;

public class ConsolidadoTotalRegistrosEstadoRowMapper implements RowMapper<ConsolidadoTotalRegistrosEstado> {

    @Override
    public ConsolidadoTotalRegistrosEstado mapRow(ResultSet rs, int rowNum) throws SQLException {
        ConsolidadoTotalRegistrosEstado detalle = new ConsolidadoTotalRegistrosEstado();
        detalle.setCantidad_registros(rs.getInt("cantidad_registros"));
        detalle.setTipo_tabla(rs.getString("tipo_tabla"));
        detalle.setEstado(rs.getString("estado"));
        return detalle;
    }

}
