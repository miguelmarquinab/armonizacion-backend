package api.ArmonizacionCatastral.Model.InformacionProcesada.MaestroObrasComplementarias;

import java.sql.ResultSet;
import java.sql.SQLException;
import org.springframework.jdbc.core.RowMapper;

public class MaestroObrasComplementarioRowMapper implements RowMapper<MaestroObrasComplementariasGeneralResponse> {

    @Override
    public MaestroObrasComplementariasGeneralResponse mapRow(ResultSet rs, int rowNum) throws SQLException {
        MaestroObrasComplementariasGeneralResponse detalle = new MaestroObrasComplementariasGeneralResponse();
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
        detalle.setObservaciones(rs.getString("observaciones"));
        detalle.setNombreEstadoProceso(rs.getString("nombreestadoproceso"));
        detalle.setNombreEstado(rs.getString("nombreestado"));
        detalle.setObservacionReporte(rs.getString("observacionesreporte"));
        detalle.setTotalCarga(rs.getInt("totalcarga"));

        return detalle;
    }

}
