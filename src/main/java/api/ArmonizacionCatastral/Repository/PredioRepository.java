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
import api.ArmonizacionCatastral.Model.InformacionProcesada.predio.PredioDetalleResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.predio.PredioDetalleRowMapper;
import api.ArmonizacionCatastral.Model.InformacionProcesada.predio.PredioHistoricoDetalleRowMapper;
import api.ArmonizacionCatastral.Model.InformacionProcesada.predio.PredioRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.predio.PredioResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.predio.PredioRowMapper;

@Repository
public class PredioRepository {

    @Autowired
    private final JdbcTemplate jdbcTemplate;

    public PredioRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<PredioResponse> ListarPredio(FilterRequest filtros) {
        String sql = "SELECT * FROM procesamiento.fnc_predio_procesada(?  , ? , ? , ? , ? , ? , ?)";
        return jdbcTemplate.query(sql, new Object[]{filtros.getIdCarga(), filtros.getNumeroPagina(), filtros.getTamanioPagina(), filtros.getEstadoProceso(), filtros.getValorBusqueda(), filtros.getFiltroBusqueda(), filtros.getUsuarioAsignacion()}, new PredioRowMapper());
    }

    public List<PredioResponse> ListarPredioSA(FilterRequest filtros) {
        String sql = "SELECT * FROM procesamiento.fnc_predio_procesadasa(?  , ? , ? , ? , ? , ? , ? , ?)";
        return jdbcTemplate.query(sql, new Object[]{filtros.getIdCarga(), filtros.getNumeroPagina(), filtros.getTamanioPagina(), filtros.getEstadoProceso(), filtros.getIdTipoValidacion(), filtros.getValorBusqueda(), filtros.getFiltroBusqueda(), filtros.getUsuarioAsignacion()}, new PredioRowMapper());
    }

    public PredioDetalleResponse DetallePredio(FilterID detalle) {
        String sql = "SELECT * FROM procesamiento.fnc_predio_detalle(?   )";
        return (PredioDetalleResponse) jdbcTemplate.queryForObject(sql, new Object[]{detalle.getIdRegistro()}, new PredioDetalleRowMapper());
    }

    public void ActualizarPredio(PredioRequest detalle) {
        String sql = "SELECT * FROM  procesamiento.fnc_predio_update(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, detalle.getIdPredio());
            ps.setString(2, detalle.getCodigoContribuyente());
            ps.setString(3, detalle.getCodigoPredio());
            ps.setString(4, detalle.getCodigoHabilitacionurbana());
            ps.setString(5, detalle.getTipoHabilitacionUrbana());
            ps.setString(6, detalle.getDescripcionHabilitacionUrbana());
            ps.setString(7, detalle.getCondicionPredio());
            ps.setString(8, detalle.getFechaAdquisicion());
            ps.setString(9, detalle.getCodigoUso());
            ps.setString(10, detalle.getDescripcionUso());
            ps.setString(11, detalle.getTipoPredio());
            ps.setString(12, detalle.getCondicionPropietario());
            ps.setString(13, detalle.getPorcentajeCondomino());
            ps.setString(14, detalle.getAreaTerreno());
            ps.setString(15, detalle.getAreaTerrenocomun());
            ps.setString(16, detalle.getArancel());
            ps.setString(17, detalle.getValorTerreno());
            ps.setString(18, detalle.getAreaConstruida());
            ps.setString(19, detalle.getAreaConstruidaComun());
            ps.setString(20, detalle.getValorAreaConstruida());
            ps.setString(21, detalle.getValorOtrasInstalaciones());
            ps.setString(22, detalle.getValorPredio());
            ps.setString(23, detalle.getObservaciones());
            ps.setString(24, detalle.getCodigoVia());
            ps.setString(25, detalle.getUsuMod());
            ps.setString(26, "");
            ps.setString(27, detalle.getCodigoEspecifico());
            ps.setString(28, detalle.getNumero());
            ps.setString(29, detalle.getInterior());
            ps.setString(30, detalle.getManzana());
            ps.setString(31, detalle.getLote());

            ps.execute();
            return null;
        });

    }

    public void EliminarPredio(EliminarRegistro detalle) {
        String sql = "SELECT * FROM  procesamiento.fnc_predio_delete(?,?  ,?  )";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, detalle.getIdRegistro());
            ps.setString(2, detalle.getCodigoUsuario());
            ps.setBoolean(3, detalle.getEstado());
            ps.execute();
            return null;
        });

    }

    public void ActualizarEstadoRegistro(ActualizarRegistro detalle) {
        String sql = "SELECT * FROM  procesamiento.fnc_predio_cerrar_registro(?,? ,?  )";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, detalle.getIdRegistro());
            ps.setString(2, detalle.getCodigoUsuario());
            ps.setString(3, detalle.getEstadoRegistro());
            ps.execute();
            return null;
        });

    }

    public List<PredioDetalleResponse> HistoricoPredio(FilterID detalle) {
        String sql = "SELECT * FROM procesamiento.fnc_predio_auditoria_detalle(?  )";
        return jdbcTemplate.query(sql, new Object[]{detalle.getIdRegistro()}, new PredioHistoricoDetalleRowMapper());
    }

    public void ActualizarEstadoRegistroMasivo(ActualizaEstadoMasivo detalle) {
        String sql = "SELECT * FROM  procesamiento.fnc_predio_cerrar_registromasivo(?,? ,?)";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setString(1, detalle.getListaRegistros());
            ps.setString(2, detalle.getCodigoUsuario());
            ps.setString(3, detalle.getEstadoRegistro());
            ps.execute();
            return null;
        });

    }
}
