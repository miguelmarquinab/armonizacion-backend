/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package api.ArmonizacionCatastral.Model.InformacionProcesada;

import java.sql.ResultSet;
import java.sql.SQLException;
import org.springframework.jdbc.core.RowMapper;

public class ConsolidadoProcesoRowMapperV2 implements RowMapper<ConsolidadoProcesoRequest>{

    @Override
    public ConsolidadoProcesoRequest mapRow(ResultSet rs, int rowNum) throws SQLException {
        ConsolidadoProcesoRequest detalle = new ConsolidadoProcesoRequest();
        detalle.setIdCarga(rs.getInt("idcarga"));
        detalle.setIdRegistro(rs.getInt("idregistro"));
        detalle.setCodigoContribuyente(rs.getString("codigocontribuyente"));
        detalle.setNumeroDocumento(rs.getString("numerodocumento"));
        detalle.setApellidoPaterno(rs.getString("apellidopaterno"));
        detalle.setApellidoMaterno(rs.getString("apellidomaterno"));
        //detalle.setRazonSocial(rs.getString("razonsocial"));
        detalle.setNombres(rs.getString("nombres"));
        detalle.setCodigoPredio(rs.getString("codigopredio"));
        detalle.setCodigoVia(rs.getString("codigovia"));
        detalle.setTipoVia(rs.getString("tipovia"));
        detalle.setNombreVia(rs.getString("nombrevia"));
        detalle.setEstadoProcesoVia(rs.getString("estadoprocesovia"));
        detalle.setCodigoHabilitacionUrbana(rs.getString("codigohabilitacionurbana"));
        detalle.setTipoHabilitacionUrbana(rs.getString("tipohabilitacionurbana"));
        detalle.setDescripcion(rs.getString("descripcion"));
        detalle.setEstadoHabilitacionUrbana(rs.getString("estadohabilitacionurbana"));
        detalle.setCodigoHu_Predio(rs.getString("codigohu_predio"));
        detalle.setDescripcionHu_Predio(rs.getString("descripcionhu_predio"));
        detalle.setManzana(rs.getString("manzana"));
        detalle.setLote(rs.getString("lote"));
        detalle.setNumero(rs.getString("numero"));
        detalle.setInterior(rs.getString("interior"));
        detalle.setCodhaburbmzlt(rs.getString("codhaburbmzlt"));
        detalle.setHuvianumero(rs.getString("huvianumero"));
        detalle.setCondicionPredio(rs.getString("condicionpredio"));
        detalle.setFechaAdquisicion(rs.getString("fechaadquisicion"));
        detalle.setCodigoUso(rs.getString("codigouso"));
        detalle.setDescripcionUso(rs.getString("descripcionuso"));
        detalle.setTipoPredio(rs.getString("tipopredio"));
        detalle.setCondicionPropietario(rs.getString("condicionpropietario"));
        detalle.setPorcentajeCondomino(rs.getString("porcentajecondomino"));
        detalle.setAreaTerreno(rs.getString("areaterreno"));
        detalle.setAreaTerrenoComun(rs.getString("areaterrenocomun"));
        detalle.setArancel(rs.getString("arancel"));
        detalle.setValorTerreno(rs.getString("valorterreno"));
        detalle.setAreaConstruida(rs.getString("areaconstruida"));
        detalle.setAreaConstruidaComun(rs.getString("areaconstruidacomun"));
        detalle.setValorCreaConstruida(rs.getString("valorareaconstruida"));
        detalle.setValorCtrasInstalaciones(rs.getString("valorotrasinstalaciones"));
        detalle.setValorPredio(rs.getString("valorpredio"));
        detalle.setValor_a_comparar_areaconstrucciones(rs.getDouble("valor_a_comparar_areaconstrucciones"));
        detalle.setUbicado_huvianumero(rs.getString("ubicado_huvianumero"));
        detalle.setUbicado_humanzanalote(rs.getString("ubicado_humanzanalote"));
        detalle.setTotalCarga(rs.getInt("totalcarga"));
        detalle.setCodigocatastral(rs.getString("codigocatastral"));
        detalle.setCodigo_hu_manzana_lote(rs.getString("codigo_hu_manzana_lote"));
        detalle.setCodigo_hu_via_numero(rs.getString("codigo_hu_via_numero"));
        detalle.setCodigocatastral_nuevo(rs.getString("codigocatastral_nuevo"));


        return detalle;
    }
}
