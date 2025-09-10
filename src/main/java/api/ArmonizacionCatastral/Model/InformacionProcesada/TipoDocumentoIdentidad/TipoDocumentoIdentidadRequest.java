package api.ArmonizacionCatastral.Model.InformacionProcesada.TipoDocumentoIdentidad;

public class TipoDocumentoIdentidadRequest {
	public int idTipoDocCarga;
	public int idCarga;
	public String tipoDocumento;
	public String observaciones;
 	public String codigoEspecifico;
 	public String usuMod;
 	
	public int getIdTipoDocCarga() {
		return idTipoDocCarga;
	}
	public int getIdCarga() {
		return idCarga;
	}
	public String getTipoDocumento() {
		return tipoDocumento;
	}
	public String getObservaciones() {
		return observaciones;
	}
	public String getCodigoEspecifico() {
		return codigoEspecifico;
	}
	public String getUsuMod() {
		return usuMod;
	}
	public void setIdTipoDocCarga(int idTipoDocCarga) {
		this.idTipoDocCarga = idTipoDocCarga;
	}
	public void setIdCarga(int idCarga) {
		this.idCarga = idCarga;
	}
	public void setTipoDocumento(String tipoDocumento) {
		this.tipoDocumento = tipoDocumento;
	}
	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}
	public void setCodigoEspecifico(String codigoEspecifico) {
		this.codigoEspecifico = codigoEspecifico;
	}
	public void setUsuMod(String usuMod) {
		this.usuMod = usuMod;
	}
 	
 	
	 
}
