package api.ArmonizacionCatastral.Model.Usuario;

import api.ArmonizacionCatastral.Model.General.Auditoria;
import lombok.Data;

@Data
public class UsuarioRequest extends Auditoria {

    private int idUsuario;
    private String codigoUsuario;
    private String nombresCompletos;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String rol;
    private String correoEletronico;
    private String contrasenia;
    private boolean estado;
    private int idDistrito;
     
     public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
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

    public String getContrasenia() {
        return contrasenia;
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

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

}
