package api.ArmonizacionCatastral.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.sql.Types;

@RestController
public class PingController {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @GetMapping("/pingdb")
    public String pingDb() {
        String info = jdbcTemplate.queryForObject(
                "select current_database()||' | '||current_user||' | '||inet_server_addr()||':'||inet_server_port()",
                String.class
        );
        return "DB-CONN => " + info;
    }

    @GetMapping("/pingdb/count")
    public Integer testCount(@RequestParam int idCarga) {
        String sql = "select count(*)::int from procesamiento.fnc_procesamiento_consolidado(?::int, ?::int, ?::int)";
        return jdbcTemplate.queryForObject(sql,
                new Object[]{ idCarga, 1, 10 },
                new int[]{ Types.INTEGER, Types.INTEGER, Types.INTEGER },
                Integer.class);
    }
}
