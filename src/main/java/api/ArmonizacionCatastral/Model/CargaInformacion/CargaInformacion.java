package api.ArmonizacionCatastral.Model.CargaInformacion;

import java.util.Date;

public class CargaInformacion {
	private int idCarga;
	private int anio;
	private String codigoLote;
	private String fechaRegistroC;
	private String usuarioRegistro;
	private String detalle;
	private String estadoProceso;
	private String nombreEstadoProceso;
	private int totalCarga;
	private String nombreDistrito;

	public int getTotalCarga() {
		return totalCarga;
	}
	public void setTotalCarga(int totalCarga) {
		this.totalCarga = totalCarga;
	}
	public int getIdCarga() {
		return idCarga;
	}
	public int getAnio() {
		return anio;
	}
	public String getCodigoLote() {
		return codigoLote;
	}
	 
	 
	public void setIdCarga(int idCarga) {
		this.idCarga = idCarga;
	}
	public void setAnio(int anio) {
		this.anio = anio;
	}
	public void setCodigoLote(String codigoLote) {
		this.codigoLote = codigoLote;
	}
	 
	public String getUsuarioRegistro() {
		return usuarioRegistro;
	}
	public String getDetalle() {
		return detalle;
	}
	public void setUsuarioRegistro(String usuarioRegistro) {
		this.usuarioRegistro = usuarioRegistro;
	}
	public void setDetalle(String detalle) {
		this.detalle = detalle;
	}
	public String getFechaRegistroC() {
		return fechaRegistroC;
	}
	public void setFechaRegistroC(String fechaRegistroC) {
		this.fechaRegistroC = fechaRegistroC;
	}
	public String getEstadoProceso() {
		return estadoProceso;
	}
	public String getNombreEstadoProceso() {
		return nombreEstadoProceso;
	}
	public void setEstadoProceso(String estadoProceso) {
		this.estadoProceso = estadoProceso;
	}
	public void setNombreEstadoProceso(String nombreEstadoProceso) {
		this.nombreEstadoProceso = nombreEstadoProceso;
	}
	public String getNombreDistrito() {
		return nombreDistrito;
	}
	public void setNombreDistrito(String nombreDistrito) {
		this.nombreDistrito = nombreDistrito;
	}
	 
	
	
}
