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
import api.ArmonizacionCatastral.Model.InformacionProcesada.habilitacionurbana.HabilitacionUrbanaDetalleResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.habilitacionurbana.HabilitacionUrbanaDetalleRowMapper;
import api.ArmonizacionCatastral.Model.InformacionProcesada.habilitacionurbana.HabilitacionUrbanaRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.habilitacionurbana.HabilitacionUrbanaResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.habilitacionurbana.HabilitacionUrbanaRowMapper;

@Repository
public class HabilitacionUrbanaRepository {

    @Autowired
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public HabilitacionUrbanaRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<HabilitacionUrbanaResponse> ListarHabilitacionUrbana(FilterRequest filtros) {
        String sql = "SELECT * FROM procesamiento.fnc_habilitacionurbana_procesada(?  , ? , ? , ? , ?)";
        return jdbcTemplate.query(sql, new Object[]{filtros.getIdCarga(), filtros.getNumeroPagina(), filtros.getTamanioPagina(), filtros.getEstadoProceso(), filtros.getFiltroBusqueda()}, new HabilitacionUrbanaRowMapper());
    }

    public List<HabilitacionUrbanaResponse> ListarHabilitacionUrbanaSA(FilterRequest filtros) {
        String sql = "SELECT * FROM procesamiento.fnc_habilitacionurbana_procesadasa(?  , ? , ? , ? , ? , ?)";
        return jdbcTemplate.query(sql, new Object[]{filtros.getIdCarga(), filtros.getNumeroPagina(), filtros.getTamanioPagina(), filtros.getEstadoProceso(), filtros.getIdTipoValidacion(), filtros.getFiltroBusqueda()}, new HabilitacionUrbanaRowMapper());
    }

    public HabilitacionUrbanaDetalleResponse DetalleHabilitacionUrbana(FilterID filtro) {
        String sql = "SELECT * FROM procesamiento.fnc_habilitacionurbana_detalle(?   )";
        return (HabilitacionUrbanaDetalleResponse) jdbcTemplate.queryForObject(sql, new Object[]{filtro.getIdRegistro()}, new HabilitacionUrbanaDetalleRowMapper());
    }

    public void ActualizarHabilitacionUrbana(HabilitacionUrbanaRequest detalle) {
        String sql = "SELECT * FROM  procesamiento.fnc_habilitacionurbana_update(?,?,?,?,?,?,?)";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, detalle.getIdHabilitacionUrbana());
            ps.setString(2, detalle.getCodigoHabilitacionUrbana());
            ps.setString(3, detalle.getTipoHabilitacionUrbana());
            ps.setString(4, detalle.getDescripcion());
            ps.setString(5, detalle.getObservacion());
            ps.setString(6, detalle.getCodigoEspecifico());
            ps.setString(7, detalle.getUsuMod());
            ps.execute();
            return null;
        });

    }

    public void EliminarHabilitacionUrbana(EliminarRegistro detalle) {
        String sql = "SELECT * FROM  procesamiento.fnc_habilitacionurbana_delete(?,?,?  )";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, detalle.getIdRegistro());
            ps.setString(2, detalle.getCodigoUsuario());
            ps.setBoolean(3, detalle.getEstado());
            ps.execute();
            return null;
        });

    }

    public void ActualizarEstadoRegistro(ActualizarRegistro detalle) {
        String sql = "SELECT * FROM  procesamiento.fnc_habilitacionurbana_cerrar_registro(?,? ,?  )";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, detalle.getIdRegistro());
            ps.setString(2, detalle.getCodigoUsuario());
            ps.setString(3, detalle.getEstadoRegistro());
            ps.execute();
            return null;
        });

    }

    public void ActualizarEstadoRegistroMasivo(ActualizaEstadoMasivo detalle) {
        String sql = "SELECT * FROM  procesamiento.fnc_habilitacionurbana_cerrar_registromasivo(?,? ,?)";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setString(1, detalle.getListaRegistros());
            ps.setString(2, detalle.getCodigoUsuario());
            ps.setString(3, detalle.getEstadoRegistro());
            ps.execute();
            return null;
        });

    }

}
