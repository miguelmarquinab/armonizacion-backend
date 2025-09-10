package api.ArmonizacionCatastral.Repository;

import api.ArmonizacionCatastral.Model.InformacionProcesada.ConsolidadoProcesoRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.ConsolidadoProcesoRowMapper;
import api.ArmonizacionCatastral.Model.InformacionProcesada.ConsolidadoTotalRegistros;
import api.ArmonizacionCatastral.Model.InformacionProcesada.ConsolidadoTotalRegistrosEstado;
import api.ArmonizacionCatastral.Model.InformacionProcesada.ConsolidadoTotalRegistrosEstadoRowMapper;
import api.ArmonizacionCatastral.Model.InformacionProcesada.ConsolidadoTotalRegistrosInconsistencias;
import api.ArmonizacionCatastral.Model.InformacionProcesada.ConsolidadoTotalRegistrosInconsistenciasRowMapper;
import api.ArmonizacionCatastral.Model.InformacionProcesada.ConsolidadoTotalRegistrosRowMapper;
import api.ArmonizacionCatastral.Model.InformacionProcesada.FilterRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.Via.ViaListaRowMapper;
import api.ArmonizacionCatastral.Model.InformacionProcesada.Via.ViaResponse;

import java.sql.Types;
import java.util.List;

import org.postgresql.util.PSQLException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementCallback;
import org.springframework.stereotype.Repository;

@Repository
public class ProcesarInformacionRepositoryV2 {

    @Autowired
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public ProcesarInformacionRepositoryV2(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void iniciarProcesarLote(int idCarga, String usuarioRegistro) {
        String sql = "SELECT procesamiento.fnc_procesar_informacion_inicio(?, ?  )";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, idCarga);
            ps.setString(2, usuarioRegistro);
            ps.execute();
            return null;
        });

    }

    public void Proceso_Inicia(int idCarga, String usuarioRegistro) {
        String sql = "SELECT original.fnc_tarea_insert( ? , ? )";
        System.out.println("" + idCarga);
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, idCarga);
            ps.setString(2, usuarioRegistro);
            ps.execute();
            return null;
        });

    }

    public void Proceso_CargaDatosEsquemaProcesamiento(int idCarga, String usuarioRegistro) {
        String sql = "SELECT procesamiento.fnc_procesar_informacion02_tablas (?, ?  )";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, idCarga);
            ps.setString(2, usuarioRegistro);
            ps.execute();
            return null;
        });

    }

    public void Proceso_ProcesaValidaciones(int idCarga, String usuarioRegistro) {
        String sql = "SELECT procesamiento.fnc_procesar_informacion03_observaciones (?, ?  )";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, idCarga);
            ps.setString(2, usuarioRegistro);
            ps.execute();
            return null;
        });

    }

    public void Proceso_ObtieneRegistrosObservados(int idCarga, String usuarioRegistro) {
        String sql = "SELECT procesamiento.fnc_procesar_informacion04_estadoproceso (?, ?  )";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, idCarga);
            ps.setString(2, usuarioRegistro);
            ps.execute();
            return null;
        });

    }

    public void Proceso_Termina(int idCarga, String usuarioRegistro) {
        String sql = "SELECT procesamiento.fnc_procesar_informacion05_fin (?, ?  )";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, idCarga);
            ps.setString(2, usuarioRegistro);
            ps.execute();
            return null;
        });

    }

    public Boolean verificarArchivos(int idCarga) {
        String sql = "SELECT procesamiento.fnc_validar_proceso(?)";
        return jdbcTemplate.queryForObject(sql, Boolean.class, idCarga);
    }

    public void ReProcesarLote(int idCarga, String usuarioRegistro) {
        String sql = "SELECT procesamiento.fnc_reprocesar_informacion(?, ?  )";
        jdbcTemplate.execute(sql, (PreparedStatementCallback<Object>) ps -> {
            ps.setInt(1, idCarga);
            ps.setString(2, usuarioRegistro);
            ps.execute();
            return null;
        });

    }

    public List<ConsolidadoProcesoRequest> ListarConsolidadoProceso(int idCarga, int numeroPagina, int tamanioPagina) {
        //String sql = "SELECT * FROM procesamiento.fnc_procesamiento_consolidado(?  , ? , ?  )";
        //return jdbcTemplate.query(sql, new Object[]{idCarga, numeroPagina, tamanioPagina}, new ConsolidadoProcesoRowMapper());
        /*
        final String sql = "SELECT * FROM procesamiento.fnc_procesamiento_consolidado(?::int, ?::int, ?::int)";
        Object[] args = { idCarga, numeroPagina, tamanioPagina };
        int[] argTypes = { Types.INTEGER, Types.INTEGER, Types.INTEGER };
        return jdbcTemplate.query(sql, args, argTypes, new ConsolidadoProcesoRowMapper());
        */
        final String sql =
                "SELECT * FROM procesamiento.fnc_procesamiento_consolidado(?::int, ?::int, ?::int)";
        Object[] args = { idCarga, numeroPagina, tamanioPagina };
        int[] types  = { Types.INTEGER, Types.INTEGER, Types.INTEGER };

        try {
            return jdbcTemplate.query(sql, args, types, new ConsolidadoProcesoRowMapper());
        } catch (DataAccessException e) {
            Throwable most = e.getMostSpecificCause();
            if (most instanceof PSQLException p) {
                System.err.println("PSQLException SQLState=" + p.getSQLState());
                System.err.println("PSQL message=" + p.getMessage());
                // opcional: p.printStackTrace();
            } else {
                System.err.println("MostSpecificCause=" + most);
            }
            throw e; // deja que suba para que veas en consola el stack real
        }
    }

    public List<ConsolidadoTotalRegistros> ListarConsolidadoTotal(int idCarga) {
        String sql = "SELECT * FROM procesamiento.fnc_consolidado_total(?   )";
        return jdbcTemplate.query(sql, new Object[]{idCarga}, new ConsolidadoTotalRegistrosRowMapper());
    }

    public List<ConsolidadoTotalRegistrosEstado> ListarConsolidadoEstado(int idCarga) {
        String sql = "SELECT * FROM procesamiento.fnc_consolidado_estados(?    )";
        return jdbcTemplate.query(sql, new Object[]{idCarga}, new ConsolidadoTotalRegistrosEstadoRowMapper());
    }

    public List<ConsolidadoTotalRegistrosInconsistencias> ListarConsolidadoInconsistencias(int idCarga) {
        String sql = "SELECT * FROM procesamiento.fnc_consolidado_observados(?   )";
        return jdbcTemplate.query(sql, new Object[]{idCarga}, new ConsolidadoTotalRegistrosInconsistenciasRowMapper());
    }
}
