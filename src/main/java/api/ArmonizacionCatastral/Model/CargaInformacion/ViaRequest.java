package api.ArmonizacionCatastral.Model.CargaInformacion;

public class ViaRequest {

    private String codigoVia;
    private String nombreVia;
    private String tipoVia;
    private String cuadra;
    private String lado;
    private String sector;
    private String manzana;
    private String origen;
    private String codigoViaDistrito;
    private String codigoHabilitacionUrbana;
    private String codigoHabilitacionUrbanaBG;

    public String getCodigoHabilitacionUrbanaBG() {
        return codigoHabilitacionUrbanaBG;
    }

    public void setCodigoHabilitacionUrbanaBG(String codigoHabilitacionUrbanaBG) {
        this.codigoHabilitacionUrbanaBG = codigoHabilitacionUrbanaBG;
    }
    public String getCodigoHabilitacionUrbana() {
        return codigoHabilitacionUrbana;
    }

    public void setCodigoHabilitacionUrbana(String codigoHabilitacionUrbana) {
        this.codigoHabilitacionUrbana = codigoHabilitacionUrbana;
    }

    public String getCodigoViaDistrito() {
        return codigoViaDistrito;
    }

    public void setCodigoViaDistrito(String codigoViaDistrito) {
        this.codigoViaDistrito = codigoViaDistrito;
    }

    public String getOrigen() {
        return origen;
    }

    public void setOrigen(String origen) {
        this.origen = origen;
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

}
