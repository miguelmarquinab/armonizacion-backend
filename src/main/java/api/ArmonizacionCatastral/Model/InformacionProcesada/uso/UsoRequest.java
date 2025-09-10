package api.ArmonizacionCatastral.Model.InformacionProcesada.uso;

public class UsoRequest {
	private int idUso;
	private String codigoUso;
	private String descripcionUso;
 	private String observacion;
	private String usuMod;
	public int getIdUso() {
		return idUso;
	}
	public String getCodigoUso() {
		return codigoUso;
	}
	public String getDescripcionUso() {
		return descripcionUso;
	}
	public String getObservacion() {
		return observacion;
	}
	public String getUsuMod() {
		return usuMod;
	}
	public void setIdUso(int idUso) {
		this.idUso = idUso;
	}
	public void setCodigoUso(String codigoUso) {
		this.codigoUso = codigoUso;
	}
	public void setDescripcionUso(String descripcionUso) {
		this.descripcionUso = descripcionUso;
	}
	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}
	public void setUsuMod(String usuMod) {
		this.usuMod = usuMod;
	}
 	
	
	

}
