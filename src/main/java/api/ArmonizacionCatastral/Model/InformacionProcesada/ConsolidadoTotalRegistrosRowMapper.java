/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package api.ArmonizacionCatastral.Model.InformacionProcesada;

import java.sql.ResultSet;
import java.sql.SQLException;
import org.springframework.jdbc.core.RowMapper;

/**
 *
 * @author lizpr
 */
public class ConsolidadoTotalRegistrosRowMapper implements RowMapper<ConsolidadoTotalRegistros>{

    @Override
    public ConsolidadoTotalRegistros mapRow(ResultSet rs, int rowNum) throws SQLException {
          ConsolidadoTotalRegistros detalle = new ConsolidadoTotalRegistros();
        detalle.setCantidad_registros(rs.getInt("cantidad_registros"));
        detalle.setTipo_tabla(rs.getString("tipo_tabla"));
 
        return detalle;
    }
    
}
