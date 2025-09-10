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
import api.ArmonizacionCatastral.Model.InformacionProcesada.TipoDocumentoIdentidad.TipoDocumentoIdentidadDetalleResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.TipoDocumentoIdentidad.TipoDocumentoIdentidadDetalleRowMapper;
import api.ArmonizacionCatastral.Model.InformacionProcesada.TipoDocumentoIdentidad.TipoDocumentoIdentidadRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.TipoDocumentoIdentidad.TipoDocumentoIdentidadResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.TipoDocumentoIdentidad.TipoDocumentoIdentidadRowMapper;
import api.ArmonizacionCatastral.Model.InformacionProcesada.TipoVia.TipoViaDetalleRowMapper;
import api.ArmonizacionCatastral.Model.InformacionProcesada.TipoVia.TipoViaResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.TipoVia.TipoViaRowMapper;

@Repository
public class TipoDocumentoIdentidadRepository {

    @Autowired
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public TipoDocumentoIdentidadRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<TipoDocumentoIdentidadResponse> ListarTipoDocumentoIdentidad(FilterRequest filtros) {
        String sql = "SELECT * FROM procesamiento.fnc_tipodocidentidad_procesada(?  , ? , ? , ? , ?)";
        return jdbcTemplate.query(sql, new Object[]{filtros.getIdCarga(), filtros.getNumeroPagina(), filtros.getTamanioPagina(), filtros.getEstadoProceso(), filtros.getFiltroBusqueda()}, new TipoDocumentoIdentidadRowMapper());
    }

    public List<TipoDocumentoIdentidadResponse> ListarTipoDocumentoIdentidadSA(FilterRequest filtros) {
        String sql = "SELECT * FROM procesamiento.fnc_tipodocidentidad_procesadasa(?  , ? , ? , ? , ? , ?)";
        return jdbcTemplate.query(sql, new Object[]{filtros.getIdCarga(), filtros.getNumeroPagina(), filtros.getTamanioPagina(), filtros.getEstadoProceso(), filtros.getIdTipoValidacion(), filtros.getFiltroBusqueda()}, new TipoDocumentoIdentidadRowMapper());
    }

    public TipoDocumentoIdentidadDetalleResponse DetalleTipoDocumentoIdentidad(FilterID filtro) {
        String sql = "SELECT * FROM procesamiento.fnc_tipodocidentidad_detalle(?   )";
        return (TipoDocumentoIdentidadDetalleResponse) jdbcTemplate.queryForObject(sql, new Object[]{filtro.getIdRegistro()}, new TipoDocumentoIdentidadDetalleRowMapper());
    }

    public void ActualizarTipoDocumentoIdentidad(TipoDocumentoIdentidadRequest detalle) {
        String sql = "SELECT * FROM  procesamiento.fnc_tipodocidentidad_update(?,?,?,?,?   )";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, detalle.getIdTipoDocCarga());
            ps.setString(2, detalle.getTipoDocumento());
            ps.setString(3, detalle.getCodigoEspecifico());
            ps.setString(4, detalle.getObservaciones());
            ps.setString(5, detalle.getUsuMod());
            ps.execute();
            return null;
        });
    }

    public void EliminarTipoDocumentoIdentidad(EliminarRegistro detalle) {
        String sql = "SELECT * FROM  procesamiento.fnc_tipodocidentidad_delete(?,?  ,?  )";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, detalle.getIdRegistro());
            ps.setString(2, detalle.getCodigoUsuario());
            ps.setBoolean(3, detalle.getEstado());
            ps.execute();
            return null;
        });

    }

    public void ActualizarEstadoRegistro(ActualizarRegistro detalle) {
        String sql = "SELECT * FROM  procesamiento.fnc_tipodocumento_cerrar_registro(?,? ,?  )";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, detalle.getIdRegistro());
            ps.setString(2, detalle.getCodigoUsuario());
            ps.setString(3, detalle.getEstadoRegistro());
            ps.execute();
            return null;
        });

    }

    public void ActualizarEstadoRegistroMasivo(ActualizaEstadoMasivo detalle) {
        String sql = "SELECT * FROM  procesamiento.fnc_tipodocumento_cerrar_registromasivo(?,? ,?)";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setString(1, detalle.getListaRegistros());
            ps.setString(2, detalle.getCodigoUsuario());
            ps.setString(3, detalle.getEstadoRegistro());
            ps.execute();
            return null;
        });

    }

}
