package api.ArmonizacionCatastral.Model.General;

public class EliminarRegistro {
	public int idRegistro;
	public String codigoUsuario;
	public Boolean estado;
	
	
	
	public Boolean getEstado() {
		return estado;
	}
	public void setEstado(Boolean estado) {
		this.estado = estado;
	}
	public int getIdRegistro() {
		return idRegistro;
	}
	public String getCodigoUsuario() {
		return codigoUsuario;
	}
	public void setIdRegistro(int idRegistro) {
		this.idRegistro = idRegistro;
	}
	public void setCodigoUsuario(String codigoUsuario) {
		this.codigoUsuario = codigoUsuario;
	}
	
	
}
