package api.ArmonizacionCatastral.Model.Persona;

public class PersonaRequest {
	private String  idusuario ;
	private String  tipopersona ;
	private String  nombres ;
	private String  apellidopaterno ;
	private String  apellidomaterno ;
	private String  nrodoc ;
	private String  direccion ;
	private String  estadocivil ;
	private String  ubigeo ;
	private String  restriccion ;
	private String  valido ;
	private String  tipoempresa ;

	private String  foto ;

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }
	
	
	public String getTipoempresa() {
		return tipoempresa;
	}
	public void setTipoempresa(String tipoempresa) {
		this.tipoempresa = tipoempresa;
	}
	public String getValido() {
		return valido;
	}
	public void setValido(String valido) {
		this.valido = valido;
	}
	public String getIdusuario() {
		return idusuario;
	}
	public String getTipopersona() {
		return tipopersona;
	}
	public String getNombres() {
		return nombres;
	}
	public String getApellidopaterno() {
		return apellidopaterno;
	}
	public String getApellidomaterno() {
		return apellidomaterno;
	}
	public String getNrodoc() {
		return nrodoc;
	}
	public String getDireccion() {
		return direccion;
	}
	public String getEstadocivil() {
		return estadocivil;
	}
	public String getUbigeo() {
		return ubigeo;
	}
	public String getRestriccion() {
		return restriccion;
	}
	public void setIdusuario(String idusuario) {
		this.idusuario = idusuario;
	}
	public void setTipopersona(String tipopersona) {
		this.tipopersona = tipopersona;
	}
	public void setNombres(String nombres) {
		this.nombres = nombres;
	}
	public void setApellidopaterno(String apellidopaterno) {
		this.apellidopaterno = apellidopaterno;
	}
	public void setApellidomaterno(String apellidomaterno) {
		this.apellidomaterno = apellidomaterno;
	}
	public void setNrodoc(String nrodoc) {
		this.nrodoc = nrodoc;
	}
	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}
	public void setEstadocivil(String estadocivil) {
		this.estadocivil = estadocivil;
	}
	public void setUbigeo(String ubigeo) {
		this.ubigeo = ubigeo;
	}
	public void setRestriccion(String restriccion) {
		this.restriccion = restriccion;
	}
	
	
}
