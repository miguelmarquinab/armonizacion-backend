package api.ArmonizacionCatastral.Model.InformacionProcesada.uso;

public class UsoResponse {
	private int idUso;
 	private int idCarga;
 	private String codigoUso;
  	private String descripcionUso;
 	private String observaciones;
 	private String estadoProceso;
 	private String fechaRegistro;
 	private String usuarioRegistro;
 	private Boolean estado;
 	private int totalCarga;
 	
 	
	public int getIdUso() {
		return idUso;
	}
	public int getIdCarga() {
		return idCarga;
	}
	public String getCodigoUso() {
		return codigoUso;
	}
	public String getDescripcionUso() {
		return descripcionUso;
	}
	public String getObservaciones() {
		return observaciones;
	}
	public String getEstadoProceso() {
		return estadoProceso;
	}
	public String getFechaRegistro() {
		return fechaRegistro;
	}
	public String getUsuarioRegistro() {
		return usuarioRegistro;
	}
	public Boolean getEstado() {
		return estado;
	}
	public int getTotalCarga() {
		return totalCarga;
	}
	public void setIdUso(int idUso) {
		this.idUso = idUso;
	}
	public void setIdCarga(int idCarga) {
		this.idCarga = idCarga;
	}
	public void setCodigoUso(String codigoUso) {
		this.codigoUso = codigoUso;
	}
	public void setDescripcionUso(String descripcionUso) {
		this.descripcionUso = descripcionUso;
	}
	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}
	public void setEstadoProceso(String estadoProceso) {
		this.estadoProceso = estadoProceso;
	}
	public void setFechaRegistro(String fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}
	public void setUsuarioRegistro(String usuarioRegistro) {
		this.usuarioRegistro = usuarioRegistro;
	}
	public void setEstado(Boolean estado) {
		this.estado = estado;
	}
	public void setTotalCarga(int totalCarga) {
		this.totalCarga = totalCarga;
	}
 	
 	 
 	  
 	
 	
}

 
  