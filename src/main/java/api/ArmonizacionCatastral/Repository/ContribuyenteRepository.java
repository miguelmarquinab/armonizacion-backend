package api.ArmonizacionCatastral.Repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementCallback;
import org.springframework.stereotype.Repository;

import api.ArmonizacionCatastral.Model.CargaInformacion.ContribuyenteRequest;
import api.ArmonizacionCatastral.Model.General.ActualizaEstadoMasivo;
import api.ArmonizacionCatastral.Model.General.ActualizarRegistro;
import api.ArmonizacionCatastral.Model.General.EliminarRegistro;
import api.ArmonizacionCatastral.Model.General.FilterID;
import api.ArmonizacionCatastral.Model.InformacionProcesada.FilterRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.Contribuyente.ContribuyenteDetalleResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.Contribuyente.ContribuyenteDetalleRowMapper;
import api.ArmonizacionCatastral.Model.InformacionProcesada.Contribuyente.ContribuyenteHistoricoDetalleRowMapper;
import api.ArmonizacionCatastral.Model.InformacionProcesada.Contribuyente.ContribuyenteResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.Contribuyente.ContribuyenteRowMapper;

@Repository
public class ContribuyenteRepository {

    @Autowired
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public ContribuyenteRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<ContribuyenteResponse> ListarContribuyente(FilterRequest filtros) {
        String sql = "SELECT * FROM procesamiento.fnc_contribuyente_procesada(?  , ? , ? , ? , ? , ? , ?)";
        return jdbcTemplate.query(sql, new Object[]{filtros.getIdCarga(), filtros.getNumeroPagina(), filtros.getTamanioPagina(), filtros.getEstadoProceso(), filtros.getValorBusqueda(), filtros.getFiltroBusqueda(), filtros.getUsuarioAsignacion()}, new ContribuyenteRowMapper());
    }

    public List<ContribuyenteResponse> ListarContribuyenteSA(FilterRequest filtros) {
        String sql = "SELECT * FROM procesamiento.fnc_contribuyente_procesadasa(?  , ? , ? , ? , ? , ? , ? , ?)";
        return jdbcTemplate.query(sql, new Object[]{filtros.getIdCarga(), filtros.getNumeroPagina(), filtros.getTamanioPagina(), filtros.getEstadoProceso(), filtros.getIdTipoValidacion(), filtros.getValorBusqueda(), filtros.getFiltroBusqueda(), filtros.getUsuarioAsignacion()}, new ContribuyenteRowMapper());

    }

    public ContribuyenteDetalleResponse DetalleContribuyente(FilterID filtro) {
        String sql = "SELECT * FROM procesamiento.fnc_contribuyente_detalle(? )";
        return (ContribuyenteDetalleResponse) jdbcTemplate.queryForObject(sql, new Object[]{filtro.getIdRegistro()}, new ContribuyenteDetalleRowMapper());
    }

    public void ActualizarContribuyente(ContribuyenteRequest detalle) {
        String sql = "SELECT * FROM  procesamiento.fnc_contribuyente_update(?,?,?,?,?,?,?,?,?,?,? ,?,?,?,? ,?,?,?,?)";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, detalle.getIdContribuyente());
            ps.setString(2, detalle.getCodigoContribuyente());
            ps.setString(3, detalle.getNombres());
            ps.setString(4, detalle.getApellidoPaterno());
            ps.setString(5, detalle.getApellidoMaterno());
            ps.setString(6, detalle.getTipoDocumento());
            ps.setString(7, detalle.getNumeroDocumento());
            ps.setString(8, null);
            ps.setString(9, null);
            ps.setDate(10, null);
            ps.setDate(11, null);
            ps.setString(12, detalle.getDomicilioFiscal());
            ps.setString(13, detalle.getGenero());
            ps.setString(14, detalle.getCorreo());
            ps.setString(15, detalle.getTelefono());
            ps.setString(16, detalle.getObservaciones());
            ps.setString(17, detalle.getCodigoEspecifico());
            ps.setString(18, detalle.getUsuarioModificacion());
            ps.setString(19, detalle.getRazonSocial());
            ps.execute();
            return null;
        });

    }

    public void EliminarContribuyente(EliminarRegistro detalle) {
        String sql = "SELECT * FROM  procesamiento.fnc_contribuyente_delete(?,? ,?  )";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, detalle.getIdRegistro());
            ps.setString(2, detalle.getCodigoUsuario());
            ps.setBoolean(3, detalle.getEstado());
            ps.execute();
            return null;
        });

    }

    public void ActualizarEstadoRegistro(ActualizarRegistro detalle) {
        String sql = "SELECT * FROM  procesamiento.fnc_contribuyente_cerrar_registro(?,? ,?  )";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, detalle.getIdRegistro());
            ps.setString(2, detalle.getCodigoUsuario());
            ps.setString(3, detalle.getEstadoRegistro());
            ps.execute();
            return null;
        });

    }

    public List<ContribuyenteDetalleResponse> HistoricoContribuyente(FilterID filtro) {
        String sql = "SELECT * FROM procesamiento.fnc_contribuyente_auditoria_detalle(?   )";
        return jdbcTemplate.query(sql, new Object[]{filtro.getIdRegistro()}, new ContribuyenteHistoricoDetalleRowMapper());
    }

    public void ActualizarEstadoRegistroMasivo(ActualizaEstadoMasivo detalle) {
        String sql = "SELECT * FROM  procesamiento.fnc_contribuyente_cerrar_registromasivo(?,? ,?)";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setString(1, detalle.getListaRegistros());
            ps.setString(2, detalle.getCodigoUsuario());
            ps.setString(3, detalle.getEstadoRegistro());
            ps.execute();
            return null;
        });

    }
}
