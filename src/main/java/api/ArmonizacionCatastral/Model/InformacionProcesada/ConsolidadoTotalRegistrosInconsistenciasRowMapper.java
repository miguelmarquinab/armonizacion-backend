package api.ArmonizacionCatastral.Model.InformacionProcesada;

import java.sql.ResultSet;
import java.sql.SQLException;
import org.springframework.jdbc.core.RowMapper;

public class ConsolidadoTotalRegistrosInconsistenciasRowMapper implements RowMapper<ConsolidadoTotalRegistrosInconsistencias> {

    @Override
    public ConsolidadoTotalRegistrosInconsistencias mapRow(ResultSet rs, int rowNum) throws SQLException {
        ConsolidadoTotalRegistrosInconsistencias detalle = new ConsolidadoTotalRegistrosInconsistencias();
        detalle.setCantidad_registros(rs.getInt("cantidad_registros"));
        detalle.setTipo_tabla(rs.getString("tipo_tabla"));
        detalle.setColumna_validada(rs.getString("columna_validada"));
        detalle.setTipo_validacion(rs.getString("tipo_validacion"));
        return detalle;
    }
}
