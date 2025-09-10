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
import api.ArmonizacionCatastral.Model.InformacionProcesada.TipoVia.TipoViaDetalleResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.TipoVia.TipoViaDetalleRowMapper;
import api.ArmonizacionCatastral.Model.InformacionProcesada.TipoVia.TipoViaRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.TipoVia.TipoViaResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.TipoVia.TipoViaRowMapper;
import api.ArmonizacionCatastral.Model.InformacionProcesada.Via.ViaResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.Via.ViaRowMapper;

@Repository
public class TipoViaRepository {

    @Autowired
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public TipoViaRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<TipoViaResponse> listarTipoVia(FilterRequest filtros) {
        String sql = "SELECT * FROM procesamiento.fnc_tipovia_procesada(?  , ? , ? , ? , ?)";
        return jdbcTemplate.query(sql, new Object[]{filtros.getIdCarga(), filtros.getNumeroPagina(), filtros.getTamanioPagina(), filtros.getEstadoProceso(), filtros.getFiltroBusqueda()}, new TipoViaRowMapper());
    }

    public List<TipoViaResponse> listarTipoViaSA(FilterRequest filtros) {
        String sql = "SELECT * FROM procesamiento.fnc_tipovia_procesadaSA(?  , ? , ? , ? , ? , ?)";
        return jdbcTemplate.query(sql, new Object[]{filtros.getIdCarga(), filtros.getNumeroPagina(), filtros.getTamanioPagina(), filtros.getEstadoProceso(), filtros.getIdTipoValidacion(), filtros.getFiltroBusqueda()}, new TipoViaRowMapper());
    }

    public TipoViaDetalleResponse DetalleTipoVia(FilterID filtro) {
        String sql = "SELECT * FROM procesamiento.fnc_tipovia_detalle(?   )";
        return (TipoViaDetalleResponse) jdbcTemplate.queryForObject(sql, new Object[]{filtro.getIdRegistro()}, new TipoViaDetalleRowMapper());
    }

    public void ActualizarTipoVia(TipoViaRequest detalle) {
        String sql = "SELECT * FROM  procesamiento.fnc_tipovia_update(?,?,?,?,?)";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, detalle.getIdTipoViaCarga());
            ps.setString(2, detalle.getTipoVia());
            ps.setString(3, detalle.getCodigoEspecifico());
            ps.setString(4, detalle.getObservaciones());
            ps.setString(5, detalle.getUsuMod());
            ps.execute();
            return null;
        });

    }

    public void EliminarTipoVia(EliminarRegistro detalle) {
        String sql = "SELECT * FROM  procesamiento.fnc_tipovia_delete(?,?  ,?  )";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, detalle.getIdRegistro());
            ps.setString(2, detalle.getCodigoUsuario());
            ps.setBoolean(3, detalle.getEstado());
            ps.execute();
            return null;
        });

    }

    public void ActualizarEstadoRegistro(ActualizarRegistro detalle) {
        String sql = "SELECT * FROM  procesamiento.fnc_tipovia_cerrar_registro(?,? ,?  )";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, detalle.getIdRegistro());
            ps.setString(2, detalle.getCodigoUsuario());
            ps.setString(3, detalle.getEstadoRegistro());
            ps.execute();
            return null;
        });
    }
    
    public void ActualizarEstadoRegistroMasivo(ActualizaEstadoMasivo detalle) {
        String sql = "SELECT * FROM  procesamiento.fnc_tipovia_cerrar_registromasivo(?,? ,?)";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setString(1, detalle.getListaRegistros());
            ps.setString(2, detalle.getCodigoUsuario());
            ps.setString(3, detalle.getEstadoRegistro());
            ps.execute();
            return null;
        });

    }
}
