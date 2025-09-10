/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package api.ArmonizacionCatastral.Model.InformacionProcesada.ObrasComplementarias;

import java.sql.ResultSet;
import java.sql.SQLException;
import org.springframework.jdbc.core.RowMapper;

public class ObrasComplementarioRowMapper implements RowMapper<ObrasComplementariaResponse> {

    @Override
    public ObrasComplementariaResponse mapRow(ResultSet rs, int rowNum) throws SQLException {
        ObrasComplementariaResponse detalle = new ObrasComplementariaResponse();
        detalle.setIdobrascom(rs.getInt("idobrascom"));
        detalle.setIdcarga(rs.getInt("idcarga"));
        detalle.setTotalCarga(rs.getInt("totalcarga"));
        detalle.setCodigoContribuyente(rs.getString("codigocontribuyente"));
        detalle.setCodigoPredio(rs.getString("codigopredio"));
        detalle.setCodigoObrascom_maestro(rs.getString("codigoobrascom_maestro"));
        detalle.setDescripcionObrascom_maestro(rs.getString("descripcionobrascom_maestro"));
        detalle.setMetraje(rs.getString("metrajeobrascom"));
        detalle.setCodigoContribuyente(rs.getString("codigocontribuyente"));
        detalle.setEstadoProceso(rs.getString("estadoproceso"));
        detalle.setFechaRegistro(rs.getString("fecharegistro"));
        detalle.setUsuarioRegistro(rs.getString("usuarioregistro"));
        detalle.setEstado(rs.getBoolean("estado"));
        detalle.setNombreEstado(rs.getString("nombreestado"));
        detalle.setObservaciones(rs.getString("observaciones"));
        detalle.setObservacionesReporte(rs.getString("observacionesreporte"));
        detalle.setNombreEstadoProceso(rs.getString("nombreestadoproceso"));

        return detalle;
    }

}
