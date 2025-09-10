package api.ArmonizacionCatastral.Repository;

import api.ArmonizacionCatastral.Model.General.ActualizaEstadoMasivo;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementCallback;
import org.springframework.stereotype.Repository;

import api.ArmonizacionCatastral.Model.General.ActualizarRegistro;
import api.ArmonizacionCatastral.Model.General.EliminarRegistro;
import api.ArmonizacionCatastral.Model.General.FilterID;
import api.ArmonizacionCatastral.Model.InformacionProcesada.FilterRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.construcciones.ConstruccionesDetalleRowMapper;
import api.ArmonizacionCatastral.Model.InformacionProcesada.construcciones.ConstruccionesRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.construcciones.ConstruccionesResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.construcciones.ConstruccionesRowMapper;

@Repository
public class ConstruccionRepository {

    @Autowired
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public ConstruccionRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<ConstruccionesResponse> ListarConstrucciones(FilterRequest filtros) {
        String sql = "SELECT * FROM procesamiento.fnc_construccion_procesada(?  , ? , ? , ? , ?, ? , ?)";
        return jdbcTemplate.query(sql, new Object[]{filtros.getIdCarga(), filtros.getNumeroPagina(), filtros.getTamanioPagina(), filtros.getEstadoProceso(), filtros.getValorBusqueda(), filtros.getFiltroBusqueda(), filtros.getUsuarioAsignacion()}, new ConstruccionesRowMapper());
    }

    public List<ConstruccionesResponse> ListarConstruccionesSA(FilterRequest filtros) {
        String sql = "SELECT * FROM procesamiento.fnc_construccion_procesadasa(?  , ? , ? , ? , ? , ? , ? , ?)";
        return jdbcTemplate.query(sql, new Object[]{filtros.getIdCarga(), filtros.getNumeroPagina(), filtros.getTamanioPagina(), filtros.getEstadoProceso(), filtros.getIdTipoValidacion(), filtros.getValorBusqueda(), filtros.getFiltroBusqueda(), filtros.getUsuarioAsignacion()}, new ConstruccionesRowMapper());
    }

    public ConstruccionesResponse DetalleConstrucciones(FilterID filtro) {
        String sql = "SELECT * FROM procesamiento.fnc_construccion_detalle(? )";
        return (ConstruccionesResponse) jdbcTemplate.queryForObject(sql, new Object[]{filtro.getIdRegistro()}, new ConstruccionesDetalleRowMapper());

    }

    public void ActualizarConstrucciones(ConstruccionesRequest detalle) {
        String sql = "SELECT * FROM  procesamiento.fnc_construccion_update(?,?,?,?,?,?,?,?,?,?,? ,?,?,?,?,?,?,?,?,?,?,?,?,?,?,? )";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, detalle.getIdConstruccion());
            ps.setString(2, "");
            ps.setString(3, detalle.getCodigoContribuyente());
            ps.setString(4, detalle.getCodigoPredio());
            ps.setString(5, detalle.getNivel());
            ps.setString(6, detalle.getAnioConstruccion());
            ps.setString(7, detalle.getClasificacion());
            ps.setString(8, detalle.getMaterialPredominante());
            ps.setString(9, detalle.getEstadoConservacion());
            ps.setString(10, detalle.getCategoriaMurosColumnas());
            ps.setString(11, detalle.getCategoriaTechos());
            ps.setString(12, detalle.getCategoriaPisos());
            ps.setString(13, detalle.getCategoriaPuertasVentanas());
            ps.setString(14, detalle.getCategoriaRevestimientos());
            ps.setString(15, detalle.getCategoriaBanios());
            ps.setString(16, detalle.getCategoriaInstalaciones());
            ps.setString(17, detalle.getAreaConstruidaPropia());
            ps.setString(18, detalle.getAreaConstruidaComun());
            ps.setString(19, detalle.getValorUnitario());
            ps.setString(20, detalle.getValorIncremento());
            ps.setString(21, detalle.getPorcentajeDepreciacion());
            ps.setString(22, detalle.getValorTotalNivel());
            ps.setString(23, detalle.getPorcentajeAreaComun());
            ps.setString(24, detalle.getObservaciones());
            ps.setString(25, "");
            ps.setString(26, detalle.getUsuMod());
            ps.execute();
            return null;
        });
    }

    public void EliminarConstrucciones(EliminarRegistro detalle) {
        String sql = "SELECT * FROM  procesamiento.fnc_construccion_delete(?,? ,?  )";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, detalle.getIdRegistro());
            ps.setString(2, detalle.getCodigoUsuario());
            ps.setBoolean(3, detalle.getEstado());
            ps.execute();
            return null;
        });

    }

    public void ActualizarProcesoConstrucciones(ActualizarRegistro detalle) {
        String sql = "SELECT * FROM  procesamiento.fnc_construccion_cerrar_registro(?,? ,?  )";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, detalle.getIdRegistro());
            ps.setString(2, detalle.getCodigoUsuario());
            ps.setString(3, detalle.getEstadoRegistro());
            ps.execute();
            return null;
        });

    }
    
    public void ActualizarEstadoRegistroMasivo(ActualizaEstadoMasivo detalle) {
        String sql = "SELECT * FROM  procesamiento.fnc_construccion_cerrar_registromasivo(?,? ,?)";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setString(1, detalle.getListaRegistros());
            ps.setString(2, detalle.getCodigoUsuario());
            ps.setString(3, detalle.getEstadoRegistro());
            ps.execute();
            return null;
        });

    }
}
