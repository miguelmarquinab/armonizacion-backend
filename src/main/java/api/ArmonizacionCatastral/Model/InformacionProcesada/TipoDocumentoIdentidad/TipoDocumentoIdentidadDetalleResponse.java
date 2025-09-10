package api.ArmonizacionCatastral.Model.InformacionProcesada.TipoDocumentoIdentidad;

public class TipoDocumentoIdentidadDetalleResponse {
	public int idTipodocCarga;
	public int idCarga;
	public String tipoDocumento;
 	public String observaciones;
 	public String codigoEspecifico;
	public int getIdTipodocCarga() {
		return idTipodocCarga;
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
	public void setIdTipodocCarga(int idTipodocCarga) {
		this.idTipodocCarga = idTipodocCarga;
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
 	
 	
 }
