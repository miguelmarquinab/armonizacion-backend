package api.ArmonizacionCatastral.Model.InformacionProcesada.TipoVia;

public class TipoViaDetalleResponse {
	public int idTipoViaCarga;
	public int idCarga;
	public String tipoVia;
 	public String codigoEspecifico;
	public String observaciones;
	
	
	public int getIdTipoViaCarga() {
		return idTipoViaCarga;
	}
	public int getIdCarga() {
		return idCarga;
	}
	public String getTipoVia() {
		return tipoVia;
	}
	public String getCodigoEspecifico() {
		return codigoEspecifico;
	}
	public String getObservaciones() {
		return observaciones;
	}
	public void setIdTipoViaCarga(int idTipoViaCarga) {
		this.idTipoViaCarga = idTipoViaCarga;
	}
	public void setIdCarga(int idCarga) {
		this.idCarga = idCarga;
	}
	public void setTipoVia(String tipoVia) {
		this.tipoVia = tipoVia;
	}
	public void setCodigoEspecifico(String codigoEspecifico) {
		this.codigoEspecifico = codigoEspecifico;
	}
	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}
	
	
	
}
