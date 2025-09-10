package api.ArmonizacionCatastral.Model.CargaInformacion;

public class CargaInformacionFilter {
	private int numeroPagina;
	private int tamanioPagina;
	private int idDistrito;
	
	
	public int getNumeroPagina() {
		return numeroPagina;
	}
	public int getTamanioPagina() {
		return tamanioPagina;
	}
	public int getIdDistrito() {
		return idDistrito;
	}
	public void setNumeroPagina(int numeroPagina) {
		this.numeroPagina = numeroPagina;
	}
	public void setTamanioPagina(int tamanioPagina) {
		this.tamanioPagina = tamanioPagina;
	}
	public void setIdDistrito(int idDistrito) {
		this.idDistrito = idDistrito;
	}
	
	
}
