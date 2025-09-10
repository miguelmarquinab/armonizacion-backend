/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package api.ArmonizacionCatastral.Model.InformacionProcesada.MaestroObrasComplementarias;

import java.sql.ResultSet;
import java.sql.SQLException;
import org.springframework.jdbc.core.RowMapper;

 
public class MaestroObrasComplementarioDetalleRowMapper implements RowMapper<MaestroObrasComplementariasResponse> {

    @Override
    public MaestroObrasComplementariasResponse mapRow(ResultSet rs, int rowNum) throws SQLException {
        MaestroObrasComplementariasResponse detalle = new MaestroObrasComplementariasResponse();
        detalle.setIdObrasComplementarias(rs.getInt("idobrascom_maestro"));
        detalle.setIdCarga(rs.getInt("idcarga"));
        detalle.setCodigoObrasComplementariasMaestro(rs.getString("codigoobrascom_maestro"));
        detalle.setDescripcionObrasComplementariasMaestro(rs.getString("descripcionobrascom_maestro"));
        detalle.setUnidadMedida(rs.getString("umedidaobrascom_maestro"));
        detalle.setValorObra(rs.getString("valorobrascom_maestro"));
        detalle.setEstadoProceso(rs.getString("estadoproceso"));
        detalle.setFechaRegistro(rs.getString("fecharegistro"));
        detalle.setUsuarioRegistro(rs.getString("usuarioregistro"));
        detalle.setEstado(rs.getBoolean("estado"));
        detalle.setObservaciones(rs.getString("observacion"));
        
        return detalle;
    }

}
