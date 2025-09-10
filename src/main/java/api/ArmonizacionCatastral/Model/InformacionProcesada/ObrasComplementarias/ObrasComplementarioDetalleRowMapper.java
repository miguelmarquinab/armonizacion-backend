/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package api.ArmonizacionCatastral.Model.InformacionProcesada.ObrasComplementarias;

 import java.sql.ResultSet;
import java.sql.SQLException;
import org.springframework.jdbc.core.RowMapper;

public class ObrasComplementarioDetalleRowMapper implements RowMapper<ObrasComplementariaDetalleResponse> {

    @Override
    public ObrasComplementariaDetalleResponse mapRow(ResultSet rs, int rowNum) throws SQLException {
        ObrasComplementariaDetalleResponse detalle = new ObrasComplementariaDetalleResponse();
        detalle.setIdobrascom(rs.getInt("idobrascom"));
        detalle.setIdcarga(rs.getInt("idcarga"));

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
        detalle.setObservaciones(rs.getString("observacion"));

        return detalle;
    }

}
