package api.ArmonizacionCatastral.Model.CargaInformacion;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

public class CargaInformacionRowMapper implements RowMapper<CargaInformacion  >{

	@Override
	public CargaInformacion mapRow(ResultSet rs, int rowNum) throws SQLException {
		CargaInformacion carga = new CargaInformacion();
		carga.setIdCarga(rs.getInt("idcarga"));
		carga.setAnio(rs.getInt("anio"));
		carga.setCodigoLote(rs.getString("codigolote"));
		carga.setUsuarioRegistro(rs.getString("usuarioregistro"));
		carga.setDetalle(rs.getString("detalles"));
		carga.setFechaRegistroC(rs.getString("fecharegistroc"));
		carga.setNombreEstadoProceso(rs.getString("nombreestadoproceso"));
		carga.setEstadoProceso(rs.getString("estadoproceso"));
		carga.setTotalCarga(rs.getInt("totalcarga"));
		carga.setNombreDistrito(rs.getString("distrito"));
	    return carga;
	}

}
