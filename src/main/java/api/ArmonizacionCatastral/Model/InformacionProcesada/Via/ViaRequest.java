package api.ArmonizacionCatastral.Model.InformacionProcesada.Via;

public class ViaRequest {
	public int idVia;
        public int idCarga;
	public String codigoVia;
	public String nombreVia;
	public String tipoVia;
	public String cuadra;
	public String lado;
	public String sector;
	public String manzana;
	public String observaciones;
	public String usuMod;
 	public String codigoEspecifico;

    public int getIdCarga() {
        return idCarga;
    }

    public void setIdCarga(int idCarga) {
        this.idCarga = idCarga;
    }
 
        
	public int getIdVia() {
		return idVia;
	}
	public String getCodigoVia() {
		return codigoVia;
	}
	public String getNombreVia() {
		return nombreVia;
	}
	public String getTipoVia() {
		return tipoVia;
	}
	public String getCuadra() {
		return cuadra;
	}
	public String getLado() {
		return lado;
	}
	public String getSector() {
		return sector;
	}
	public String getManzana() {
		return manzana;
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
	public void setIdVia(int idVia) {
		this.idVia = idVia;
	}
	public void setCodigoVia(String codigoVia) {
		this.codigoVia = codigoVia;
	}
	public void setNombreVia(String nombreVia) {
		this.nombreVia = nombreVia;
	}
	public void setTipoVia(String tipoVia) {
		this.tipoVia = tipoVia;
	}
	public void setCuadra(String cuadra) {
		this.cuadra = cuadra;
	}
	public void setLado(String lado) {
		this.lado = lado;
	}
	public void setSector(String sector) {
		this.sector = sector;
	}
	public void setManzana(String manzana) {
		this.manzana = manzana;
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
