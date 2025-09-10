package api.ArmonizacionCatastral.Model.Usuario;

import lombok.Data;

@Data
public class UsuarioFilter {

    private String codigoUsuario;
    private String rol;
    private int idUsuario;
    private int numeroPagina;
    private int tamanioPagina;
    private int idDistrito;

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    public String getCodigoUsuario() {
        return codigoUsuario;
    }

    public String getRol() {
        return rol;
    }

    public void setCodigoUsuario(String codigoUsuario) {
        this.codigoUsuario = codigoUsuario;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public int getNumeroPagina() {
        return numeroPagina;
    }

    public int getTamanioPagina() {
        return tamanioPagina;
    }

    public void setNumeroPagina(int numeroPagina) {
        this.numeroPagina = numeroPagina;
    }

    public void setTamanioPagina(int tamanioPagina) {
        this.tamanioPagina = tamanioPagina;
    }

}
