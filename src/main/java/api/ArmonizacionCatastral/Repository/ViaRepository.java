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
import api.ArmonizacionCatastral.Model.InformacionProcesada.Via.ViaDetalleResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.Via.ViaHistoricoRowMapper;
import api.ArmonizacionCatastral.Model.InformacionProcesada.Via.ViaListaRowMapper;
import api.ArmonizacionCatastral.Model.InformacionProcesada.Via.ViaRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.Via.ViaResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.Via.ViaRowMapper;

@Repository
public class ViaRepository {

    @Autowired
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public ViaRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<ViaResponse> ListarVia(FilterRequest filtros) {
        String sql = "SELECT * FROM procesamiento.fnc_via_procesada(?  , ? , ? , ? , ? , ? , ?)";
        return jdbcTemplate.query(sql, new Object[]{filtros.getIdCarga(), filtros.getNumeroPagina(), filtros.getTamanioPagina(), filtros.getEstadoProceso(), filtros.getValorBusqueda(), filtros.getFiltroBusqueda(), filtros.getUsuarioAsignacion()}, new ViaListaRowMapper());

    }

    public List<ViaResponse> listarViaSA(FilterRequest filtros) {
        String sql = "SELECT * FROM procesamiento.fnc_via_procesadasa(?  , ? , ? , ? , ? , ? , ? , ?)";
        return jdbcTemplate.query(sql, new Object[]{filtros.getIdCarga(), filtros.getNumeroPagina(), filtros.getTamanioPagina(), filtros.getEstadoProceso(), filtros.getIdTipoValidacion(), filtros.getValorBusqueda(), filtros.getFiltroBusqueda(), filtros.getUsuarioAsignacion()}, new ViaListaRowMapper());
    }

    public ViaDetalleResponse DetalleVia(FilterID detalle) {
        String sql = "SELECT * FROM procesamiento.fnc_via_detalle(?   )";
        return (ViaDetalleResponse) jdbcTemplate.queryForObject(sql, new Object[]{detalle.getIdRegistro()}, new ViaRowMapper());
    }

    public void ActualizarVia(ViaRequest detalle) {
        String sql = "SELECT * FROM  procesamiento.fnc_via_update(?,?,?,?,?,?,?,?,?,?,?)";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, detalle.getIdVia());
            ps.setString(2, detalle.getCodigoVia());
            ps.setString(3, detalle.getNombreVia());
            ps.setString(4, detalle.getTipoVia());
            ps.setString(5, detalle.getCodigoEspecifico());
            ps.setString(6, detalle.getCuadra());
            ps.setString(7, detalle.getLado());
            ps.setString(8, detalle.getSector());
            ps.setString(9, detalle.getManzana());
            ps.setString(10, detalle.getObservaciones());
            ps.setString(11, detalle.getUsuMod());
            ps.execute();
            return null;
        });
    }

    public void EliminarVia(EliminarRegistro detalle) {
        String sql = "SELECT * FROM  procesamiento.fnc_via_delete(?,?  ,? )";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, detalle.getIdRegistro());
            ps.setString(2, detalle.getCodigoUsuario());
            ps.setBoolean(3, detalle.getEstado());
            ps.execute();
            return null;
        });

    }

    public void ActualizarEstadoRegistro(ActualizarRegistro detalle) {
        String sql = "SELECT * FROM  procesamiento.fnc_via_cerrar_registro(?,? ,?  )";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, detalle.getIdRegistro());
            ps.setString(2, detalle.getCodigoUsuario());
            ps.setString(3, detalle.getEstadoRegistro());
            ps.execute();
            return null;
        });

    }

    public List<ViaDetalleResponse> HistoricoVia(FilterID detalle) {
        String sql = "SELECT * FROM procesamiento.fnc_via_auditoria_detalle(?   )";
        return jdbcTemplate.query(sql, new Object[]{detalle.getIdRegistro()}, new ViaHistoricoRowMapper());

    }

    public void RegistrarVia(ViaRequest detalle) {
        String sql = "SELECT * FROM  procesamiento.fnc_insertarvia(?,?,?,?,?,?,?,?,?,? ,?)";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, detalle.getIdCarga());
            ps.setString(2, detalle.getCodigoVia());
            ps.setString(3, detalle.getNombreVia());
            ps.setString(4, detalle.getTipoVia());
            ps.setString(5, detalle.getCodigoEspecifico());
            ps.setString(6, detalle.getCuadra());
            ps.setString(7, detalle.getLado());
            ps.setString(8, detalle.getSector());
            ps.setString(9, detalle.getManzana());
            ps.setString(10, detalle.getObservaciones());
            ps.setString(11, detalle.getUsuMod());
            ps.execute();
            return null;
        });
    }
    
    public void ActualizarEstadoRegistroMasivo(ActualizaEstadoMasivo detalle) {
        String sql = "SELECT * FROM  procesamiento.fnc_via_cerrar_registromasivo(?,? ,?)";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setString(1, detalle.getListaRegistros());
            ps.setString(2, detalle.getCodigoUsuario());
            ps.setString(3, detalle.getEstadoRegistro());
            ps.execute();
            return null;
        });

    }

}
