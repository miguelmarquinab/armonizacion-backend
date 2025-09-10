package api.ArmonizacionCatastral.Model.InformacionProcesada.TipoVia;

public class TipoViaRequest {
	public int idTipoViaCarga;
	public int idCarga;
	public String tipoVia;
 	public String observaciones;
  	public String usuMod;
 	public String codigoEspecifico;
	public int getIdTipoViaCarga() {
		return idTipoViaCarga;
	}
	public int getIdCarga() {
		return idCarga;
	}
	public String getTipoVia() {
		return tipoVia;
	}
	public String getObservaciones() {
		return observaciones;
	}
	public String getUsuMod() {
		return usuMod;
	}
	public String getCodigoEspecifico() {
		return codigoEspecifico;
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
	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}
	public void setUsuMod(String usuMod) {
		this.usuMod = usuMod;
	}
	public void setCodigoEspecifico(String codigoEspecifico) {
		this.codigoEspecifico = codigoEspecifico;
	}
 	
 
	 
	
	
}
