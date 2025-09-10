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
import api.ArmonizacionCatastral.Model.InformacionProcesada.ObrasComplementarias.ObrasComplementariaDetalleResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.ObrasComplementarias.ObrasComplementariaRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.ObrasComplementarias.ObrasComplementariaResponse;
import api.ArmonizacionCatastral.Model.InformacionProcesada.ObrasComplementarias.ObrasComplementarioDetalleRowMapper;
import api.ArmonizacionCatastral.Model.InformacionProcesada.ObrasComplementarias.ObrasComplementarioRowMapper;
 
@Repository
public class ObrasComplementariasRepository {

    @Autowired
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public ObrasComplementariasRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<ObrasComplementariaResponse> Listar (FilterRequest filtros) {
        String sql = "SELECT * FROM procesamiento.fnc_obrascomplementarias_procesada(?  , ? , ? , ? , ? , ? ,? , ?)";
         System.out.println("getIdCarga " +filtros.getIdCarga());
        System.out.println("getNumeroPagina " +filtros.getNumeroPagina());
        System.out.println("getTamanioPagina " +filtros.getTamanioPagina());
        System.out.println("getEstadoProceso " +filtros.getEstadoProceso());
        System.out.println("getValorBusqueda " +filtros.getValorBusqueda());
        System.out.println("getFiltroBusqueda " +filtros.getFiltroBusqueda());
        return jdbcTemplate.query(sql, new Object[]{ filtros.getIdCarga(),
                                                     filtros.getIdTipoValidacion(),   
                                                     filtros.getEstadoProceso(),
                                                     filtros.getNumeroPagina(), 
                                                     filtros.getTamanioPagina(), 
                                                     filtros.getUsuarioAsignacion(), 
                                                     filtros.getValorBusqueda(), 
                                                     filtros.getFiltroBusqueda()}, new ObrasComplementarioRowMapper());
 
    }

    public List<ObrasComplementariaResponse> ListarSA(FilterRequest filtros) {
        String sql = "SELECT * FROM procesamiento.fnc_obrascomplementarias_procesadasa(?  , ? , ? , ? , ? , ?)";
        return jdbcTemplate.query(sql, new Object[]{filtros.getIdCarga(), filtros.getNumeroPagina(), filtros.getTamanioPagina(), filtros.getEstadoProceso(), filtros.getValorBusqueda(), filtros.getFiltroBusqueda()}, new ObrasComplementarioRowMapper());
    }

    public ObrasComplementariaDetalleResponse DetalleRegistro(FilterID filtro) {
        String sql = "SELECT * FROM procesamiento.fnc_obrascomplementarias_detalle(?   )";
        return (ObrasComplementariaDetalleResponse) jdbcTemplate.queryForObject(sql, new Object[]{filtro.getIdRegistro()}, new ObrasComplementarioDetalleRowMapper());
    }

    public void ActualizarRegistro(ObrasComplementariaRequest detalle) {
        String sql = "SELECT * FROM  procesamiento.fnc_obrascomplementarias_update(?,?,?,?,?,?,?,?)";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, detalle.getIdObraComplementaria());
            ps.setString(2, detalle.getCodigoContribuyente());
            ps.setString(3, detalle.getCodigoPredio());
            ps.setString(4, detalle.getCodigoObrasComplementarias());
            ps.setString(5, detalle.getDescriocionObrasComplementarias());
            ps.setString(6, detalle.getMetraje());
            ps.setString(7, detalle.getObservacion());
            ps.setString(8, detalle.getUsuMod());
            ps.execute();
            return null;
        });

    }

    public void EliminarRegistro(EliminarRegistro detalle) {
        String sql = "SELECT * FROM  procesamiento.fnc_obrascomplementarias_delete(?,?,?  )";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, detalle.getIdRegistro());
            ps.setString(2, detalle.getCodigoUsuario());
            ps.setBoolean(3, detalle.getEstado());
            ps.execute();
            return null;
        });

    }

    public void ActualizarEstadoRegistro(ActualizarRegistro detalle) {
        String sql = "SELECT * FROM  procesamiento.fnc_obrascomplementarias_cerrar_registro(?,? ,?  )";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, detalle.getIdRegistro());
            ps.setString(2, detalle.getCodigoUsuario());
            ps.setString(3, detalle.getEstadoRegistro());
            ps.execute();
            return null;
        });

    }
    
    public void ActualizarEstadoRegistroMasivo(ActualizaEstadoMasivo detalle) {
        String sql = "SELECT * FROM  procesamiento.fnc_obrascomplementarias_cerrar_registromasivo(?,? ,?)";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setString(1, detalle.getListaRegistros());
            ps.setString(2, detalle.getCodigoUsuario());
            ps.setString(3, detalle.getEstadoRegistro());
            ps.execute();
            return null;
        });

    }

}
