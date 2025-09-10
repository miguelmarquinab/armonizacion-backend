package api.ArmonizacionCatastral.Model.Usuario;

import api.ArmonizacionCatastral.Model.General.Auditoria;

public class UsuarioRestablecer extends Auditoria{

    private int idUsuario;
    private String contrasenia;
    

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }

}

