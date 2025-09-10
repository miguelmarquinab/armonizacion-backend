package api.ArmonizacionCatastral.Model.Usuario;

public class UsuarioUpdateRequest {
	private int idUsuario;
	private String codigoUsuario;
	private String nombresCompletos;
	private String apellidoPaterno;
	private String apellidoMaterno;
	private String rol;
	private String correoEletronico;
	private boolean estado;
	private String usuMod;
	private int idDistrito;
    
     public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }
	
	public String getUsuMod() {
		return usuMod;
	}
	public void setUsuMod(String usuMod) {
		this.usuMod = usuMod;
	}
	public int getIdUsuario() {
		return idUsuario;
	}
	public String getCodigoUsuario() {
		return codigoUsuario;
	}
	public String getNombresCompletos() {
		return nombresCompletos;
	}
	public String getApellidoPaterno() {
		return apellidoPaterno;
	}
	public String getApellidoMaterno() {
		return apellidoMaterno;
	}
	public String getRol() {
		return rol;
	}
	public String getCorreoEletronico() {
		return correoEletronico;
	}
	public boolean isEstado() {
		return estado;
	}
	public void setIdUsuario(int idUsuario) {
		this.idUsuario = idUsuario;
	}
	public void setCodigoUsuario(String codigoUsuario) {
		this.codigoUsuario = codigoUsuario;
	}
	public void setNombresCompletos(String nombresCompletos) {
		this.nombresCompletos = nombresCompletos;
	}
	public void setApellidoPaterno(String apellidoPaterno) {
		this.apellidoPaterno = apellidoPaterno;
	}
	public void setApellidoMaterno(String apellidoMaterno) {
		this.apellidoMaterno = apellidoMaterno;
	}
	public void setRol(String rol) {
		this.rol = rol;
	}
	public void setCorreoEletronico(String correoEletronico) {
		this.correoEletronico = correoEletronico;
	}
	public void setEstado(boolean estado) {
		this.estado = estado;
	}
	
	
	
}
