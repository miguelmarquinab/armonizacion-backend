package api.ArmonizacionCatastral.Model.InformacionProcesada.predio;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

public class PredioRowMapper implements RowMapper<PredioResponse> {

    @Override
    public PredioResponse mapRow(ResultSet rs, int rowNum) throws SQLException {
        PredioResponse detalle = new PredioResponse();
        detalle.setIdPredio(rs.getInt("idpredio"));
        detalle.setIdCarga(rs.getInt("idcarga"));
        detalle.setCodigoContribuyente(rs.getString("codigocontribuyente"));
        detalle.setCodigoPredio(rs.getString("codigopredio"));
        detalle.setCodigoHabilitacionurbana(rs.getString("codigohabilitacionurbana"));
        detalle.setTipoHabilitacionUrbana(rs.getString("tipohabilitacionurbana"));
        detalle.setDescripcionHabilitacionUrbana(rs.getString("descripcionhabilitacionurbana"));
        detalle.setCondicionPredio(rs.getString("condicionpredio"));
        detalle.setFechaAdquisicion(rs.getString("fechaadquisicion"));
        detalle.setCodigoUso(rs.getString("codigouso"));
        detalle.setDescripcionUso(rs.getString("descripcionuso"));
        detalle.setTipoPredio(rs.getString("tipopredio"));
        detalle.setCondicionPropietario(rs.getString("condicionpropietario"));
        detalle.setPorcentajeCondomino(rs.getString("porcentajecondomino"));
        detalle.setAreaTerrenocomun(rs.getString("areaterrenocomun"));
        detalle.setArancel(rs.getString("arancel"));
        detalle.setAreaTerreno(rs.getString("areaterreno"));
        detalle.setValorTerreno(rs.getString("valorterreno"));
        detalle.setAreaConstruida(rs.getString("areaconstruida"));
        detalle.setAreaConstruidaComun(rs.getString("areaconstruidacomun"));
        detalle.setValorAreaConstruida(rs.getString("valorareaconstruida"));
        detalle.setValorOtrasInstalaciones(rs.getString("valorotrasinstalaciones"));
        detalle.setValorPredio(rs.getString("valorpredio"));
        detalle.setCodigoVia(rs.getString("codigovia"));
        detalle.setEstadoProceso(rs.getString("estadoproceso"));
        detalle.setObservaciones(rs.getString("observaciones"));
        detalle.setTotalCarga(rs.getInt("totalcarga"));
        detalle.setNumero(rs.getString("numero"));
        detalle.setInterior(rs.getString("interior"));
        detalle.setManzana(rs.getString("manzana"));
        detalle.setLote(rs.getString("lote"));
        detalle.setEstado(rs.getBoolean("estado"));
        detalle.setObservacionesReporte(rs.getString("observacionesreporte"));
        detalle.setNombreEstadoProceso(rs.getString("nombreestadoproceso"));
        detalle.setNombreVia(rs.getString("nombrevia"));
        detalle.setCodigoCatastral(rs.getString("codigocatastral"));
        detalle.setCodigoCatastralNuevo(rs.getString("codigocatastral_nuevo"));
        return detalle;

    }

}
