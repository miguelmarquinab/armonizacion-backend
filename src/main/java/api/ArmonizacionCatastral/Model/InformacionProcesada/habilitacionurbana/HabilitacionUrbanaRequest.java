package api.ArmonizacionCatastral.Model.InformacionProcesada.habilitacionurbana;

public class HabilitacionUrbanaRequest {
	private int idHabilitacionUrbana;
	private String codigoHabilitacionUrbana;
	private String tipoHabilitacionUrbana;
	private String descripcion;
	private String observacion;
	private String usuMod;
	private String codigoEspecifico;
	
	
	
	public String getCodigoEspecifico() {
		return codigoEspecifico;
	}
	public void setCodigoEspecifico(String codigoEspecifico) {
		this.codigoEspecifico = codigoEspecifico;
	}
	public int getIdHabilitacionUrbana() {
		return idHabilitacionUrbana;
	}
	public String getCodigoHabilitacionUrbana() {
		return codigoHabilitacionUrbana;
	}
	public String getTipoHabilitacionUrbana() {
		return tipoHabilitacionUrbana;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public String getObservacion() {
		return observacion;
	}
	public String getUsuMod() {
		return usuMod;
	}
	public void setIdHabilitacionUrbana(int idHabilitacionUrbana) {
		this.idHabilitacionUrbana = idHabilitacionUrbana;
	}
	public void setCodigoHabilitacionUrbana(String codigoHabilitacionUrbana) {
		this.codigoHabilitacionUrbana = codigoHabilitacionUrbana;
	}
	public void setTipoHabilitacionUrbana(String tipoHabilitacionUrbana) {
		this.tipoHabilitacionUrbana = tipoHabilitacionUrbana;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}
	public void setUsuMod(String usuMod) {
		this.usuMod = usuMod;
	}
 
	
	
 	 
	

}
