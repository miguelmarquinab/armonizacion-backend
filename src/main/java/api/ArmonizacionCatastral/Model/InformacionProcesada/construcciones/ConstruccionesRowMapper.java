package api.ArmonizacionCatastral.Model.InformacionProcesada.construcciones;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

public class ConstruccionesRowMapper implements RowMapper<ConstruccionesResponse> {

    @Override
    public ConstruccionesResponse mapRow(ResultSet rs, int rowNum) throws SQLException {
        ConstruccionesResponse detalle = new ConstruccionesResponse();
        detalle.setIdCarga(rs.getInt("idcarga"));
        detalle.setIdConstruccion(rs.getInt("idConstruccion"));
        detalle.setTotalCarga(rs.getInt("totalcarga"));
        detalle.setEstado(rs.getBoolean("estado"));
        detalle.setCodigoLote(rs.getString("codigoLote"));
        detalle.setCodigoContribuyente(rs.getString("codigoContribuyente"));
        detalle.setCodigoPredio(rs.getString("codigoPredio"));
        detalle.setNivel(rs.getString("nivel"));
        detalle.setAnioConstruccion(rs.getString("anioConstruccion"));
        detalle.setClasificacion(rs.getString("clasificacion"));
        detalle.setMaterialPredominante(rs.getString("materialPredominante"));
        detalle.setEstadoConservacion(rs.getString("estadoConservacion"));
        detalle.setCategoriaMurosColumnas(rs.getString("categoriaMurosColumnas"));
        detalle.setCategoriaTechos(rs.getString("categoriaTechos"));
        detalle.setCategoriaPisos(rs.getString("categoriaPisos"));
        detalle.setCategoriaPuertasVentanas(rs.getString("categoriaPuertasVentanas"));
        detalle.setCategoriaRevestimientos(rs.getString("categoriaRevestimientos"));
        detalle.setCategoriaBanios(rs.getString("categoriaBanios"));
        detalle.setCategoriaInstalaciones(rs.getString("categoriaInstalaciones"));
        detalle.setAreaConstruidaPropia(rs.getString("areaConstruidaPropia"));
        detalle.setAreaConstruidaComun(rs.getString("areaConstruidaComun"));
        detalle.setValorUnitario(rs.getString("valorUnitario"));
        detalle.setValorIncremento(rs.getString("valorIncremento"));
        detalle.setPorcentajeDepreciacion(rs.getString("porcentajeDepreciacion"));
        detalle.setValorTotalNivel(rs.getString("valorTotalNivel"));
        detalle.setPorcentajeAreaComun(rs.getString("porcentajeAreaComun"));
        detalle.setEstadoProceso(rs.getString("estadoProceso"));
        detalle.setFechaRegistro(rs.getString("fechaRegistro"));
        detalle.setUsuarioRegistro(rs.getString("usuarioRegistro"));
        detalle.setObservaciones(rs.getString("observaciones"));
        detalle.setObservacionesReporte(rs.getString("observacionesreporte"));
        detalle.setNombreEstadoProceso(rs.getString("nombreestadoproceso"));

        return detalle;

    }

}
