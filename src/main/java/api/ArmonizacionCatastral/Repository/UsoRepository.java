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
import api.ArmonizacionCatastral.Model.InformacionProcesada.uso.UsoDetalleResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.uso.UsoDetalleRowMapper;
import api.ArmonizacionCatastral.Model.InformacionProcesada.uso.UsoRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.uso.UsoResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.uso.UsoRowMapper;

@Repository
public class UsoRepository {

    @Autowired
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public UsoRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<UsoResponse> ListarUso(FilterRequest filtros) {
        String sql = "SELECT * FROM procesamiento.fnc_uso_procesada(?  , ? , ? , ? , ?)";
        return jdbcTemplate.query(sql, new Object[]{filtros.getIdCarga(), filtros.getNumeroPagina(), filtros.getTamanioPagina(), filtros.getEstadoProceso(), filtros.getFiltroBusqueda()}, new UsoRowMapper());
    }

    public List<UsoResponse> ListarUsoSA(FilterRequest filtros) {
        String sql = "SELECT * FROM procesamiento.fnc_uso_procesadasa(?  , ? , ? , ? , ? , ?)";
        return jdbcTemplate.query(sql, new Object[]{filtros.getIdCarga(), filtros.getNumeroPagina(), filtros.getTamanioPagina(), filtros.getEstadoProceso(), filtros.getIdTipoValidacion(), filtros.getFiltroBusqueda()}, new UsoRowMapper());
    }

    public UsoDetalleResponse DetalleUso(FilterID filtro) {
        String sql = "SELECT * FROM procesamiento.fnc_Uso_detalle(?   )";
        return (UsoDetalleResponse) jdbcTemplate.queryForObject(sql, new Object[]{filtro.getIdRegistro()}, new UsoDetalleRowMapper());
    }

    public void ActualizarUso(UsoRequest detalle) {
        String sql = "SELECT * FROM  procesamiento.fnc_uso_update(?,?,?,?,?)";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, detalle.getIdUso());
            ps.setString(2, detalle.getCodigoUso());
            ps.setString(3, detalle.getDescripcionUso());
            ps.setString(4, detalle.getObservacion());
            ps.setString(5, detalle.getUsuMod());
            ps.execute();
            return null;
        });

    }

    public void EliminarUso(EliminarRegistro detalle) {
        String sql = "SELECT * FROM  procesamiento.fnc_uso_delete(?,?  ,?  )";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, detalle.getIdRegistro());
            ps.setString(2, detalle.getCodigoUsuario());
            ps.setBoolean(3, detalle.getEstado());
            ps.execute();
            return null;
        });

    }

    public void ActualizarEstadoRegistro(ActualizarRegistro detalle) {
        String sql = "SELECT * FROM  procesamiento.fnc_uso_cerrar_registro(?,? ,?  )";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, detalle.getIdRegistro());
            ps.setString(2, detalle.getCodigoUsuario());
            ps.setString(3, detalle.getEstadoRegistro());
            ps.execute();
            return null;
        });

    }

    public void ActualizarEstadoRegistroMasivo(ActualizaEstadoMasivo detalle) {
        String sql = "SELECT * FROM  procesamiento.fnc_uso_cerrar_registromasivo(?,? ,?)";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setString(1, detalle.getListaRegistros());
            ps.setString(2, detalle.getCodigoUsuario());
            ps.setString(3, detalle.getEstadoRegistro());
            ps.execute();
            return null;
        });

    }

}
