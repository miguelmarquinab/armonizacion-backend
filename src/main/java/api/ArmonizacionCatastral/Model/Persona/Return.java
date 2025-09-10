package api.ArmonizacionCatastral.Model.Persona;

public class Return {

    private String coResultado;
    private String deResultado;

    private DatosPersona datosPersona;

    public String getDeResultado() {
        return deResultado;
    }

    public void setDeResultado(String deResultado) {
        this.deResultado = deResultado;
    }

    public String getCoResultado() {
        return coResultado;
    }

    public void setCoResultado(String coResultado) {
        this.coResultado = coResultado;
    }

    public DatosPersona getDatosPersona() {
        return datosPersona;
    }

    public void setDatosPersona(DatosPersona datosPersona) {
        this.datosPersona = datosPersona;
    }
}
