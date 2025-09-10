package api.ArmonizacionCatastral.Model.General;

public class ActualizarRegistro {
	public int idRegistro;
	public String codigoUsuario;
	public String estadoRegistro;
	
	
	public int getIdRegistro() {
		return idRegistro;
	}
	public String getCodigoUsuario() {
		return codigoUsuario;
	}
	public String getEstadoRegistro() {
		return estadoRegistro;
	}
	public void setIdRegistro(int idRegistro) {
		this.idRegistro = idRegistro;
	}
	public void setCodigoUsuario(String codigoUsuario) {
		this.codigoUsuario = codigoUsuario;
	}
	public void setEstadoRegistro(String estadoRegistro) {
		this.estadoRegistro = estadoRegistro;
	}
}
