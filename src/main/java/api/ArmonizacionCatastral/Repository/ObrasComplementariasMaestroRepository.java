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
import api.ArmonizacionCatastral.Model.InformacionProcesada.MaestroObrasComplementarias.MaestroObrasComplementariasGeneralResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.MaestroObrasComplementarias.MaestroObrasComplementariasRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.MaestroObrasComplementarias.MaestroObrasComplementariasResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.MaestroObrasComplementarias.MaestroObrasComplementarioDetalleRowMapper;
import api.ArmonizacionCatastral.Model.InformacionProcesada.MaestroObrasComplementarias.MaestroObrasComplementarioRowMapper;

@Repository
public class ObrasComplementariasMaestroRepository {

    @Autowired
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public ObrasComplementariasMaestroRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<MaestroObrasComplementariasGeneralResponse> Listar(FilterRequest filtros) {
        String sql = "SELECT * FROM procesamiento.fnc_obrascomplementarias_maestro_procesada(?  , ? , ? , ? , ? , ?)";
        System.out.println("getIdCarga " +filtros.getIdCarga());
        System.out.println("getNumeroPagina " +filtros.getNumeroPagina());
        System.out.println("getTamanioPagina " +filtros.getTamanioPagina());
        System.out.println("getEstadoProceso " +filtros.getEstadoProceso());
        System.out.println("getValorBusqueda " +filtros.getValorBusqueda());
        System.out.println("getFiltroBusqueda " +filtros.getFiltroBusqueda());

        return jdbcTemplate.query(sql, new Object[]{filtros.getIdCarga(), filtros.getNumeroPagina(), filtros.getTamanioPagina(), filtros.getEstadoProceso(), filtros.getValorBusqueda(), filtros.getFiltroBusqueda()}, new MaestroObrasComplementarioRowMapper());

    }

    public List<MaestroObrasComplementariasGeneralResponse> ListarSA(FilterRequest filtros) {
        String sql = "SELECT * FROM procesamiento.fnc_obrascomplementarias_maestro_procesadasa(?  , ? , ? , ? , ? , ?)";
        return jdbcTemplate.query(sql, new Object[]{filtros.getIdCarga(), filtros.getNumeroPagina(), filtros.getTamanioPagina(), filtros.getEstadoProceso(), filtros.getValorBusqueda(), filtros.getFiltroBusqueda()}, new MaestroObrasComplementarioRowMapper());
    }

    public MaestroObrasComplementariasResponse DetalleRegistro(FilterID filtro) {
        String sql = "SELECT * FROM procesamiento.fnc_obrascomplementarias_maestro_detalle(?   )";
        return (MaestroObrasComplementariasResponse) jdbcTemplate.queryForObject(sql, new Object[]{filtro.getIdRegistro()}, new MaestroObrasComplementarioDetalleRowMapper());
    }

    public void ActualizarRegistro(MaestroObrasComplementariasRequest detalle) {
        String sql = "SELECT * FROM  procesamiento.fnc_obrascomplementarias_maestro_update(?,?,?,?,?,?,?)";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, detalle.getIdObrasComplementarias());
            ps.setString(2, detalle.getCodigoObrasComplementariasMaestro());
            ps.setString(3, detalle.getDescripcionObrasComplementariasMaestro());
            ps.setString(4, detalle.getUnidadMedida());
            ps.setString(5, detalle.getValorObra());
            ps.setString(6, detalle.getObservacion());
            ps.setString(7, detalle.getUsuMod());
            ps.execute();
            return null;
        });
    }

    public void EliminarRegistro(EliminarRegistro detalle) {
        String sql = "SELECT * FROM  procesamiento.fnc_obrascomplementarias_maestro_delete(?,?,?  )";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, detalle.getIdRegistro());
            ps.setString(2, detalle.getCodigoUsuario());
            ps.setBoolean(3, detalle.getEstado());
            ps.execute();
            return null;
        });

    }

    public void ActualizarEstadoRegistro(ActualizarRegistro detalle) {
        String sql = "SELECT * FROM  procesamiento.fnc_obrascomplementarias_maestro_cerrar_registro(?,? ,?  )";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, detalle.getIdRegistro());
            ps.setString(2, detalle.getCodigoUsuario());
            ps.setString(3, detalle.getEstadoRegistro());
            ps.execute();
            return null;
        });

    }

    public void ActualizarEstadoRegistroMasivo(ActualizaEstadoMasivo detalle) {
        String sql = "SELECT * FROM  procesamiento.fnc_obrascomplementarias_maestro_cerrar_registromasivo(?,? ,?)";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setString(1, detalle.getListaRegistros());
            ps.setString(2, detalle.getCodigoUsuario());
            ps.setString(3, detalle.getEstadoRegistro());
            ps.execute();
            return null;
        });

    }

}
