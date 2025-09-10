package api.ArmonizacionCatastral.Model.InformacionProcesada.Via;

public class ViaDetalleResponse {

    public int idVia;
    public int idCarga;
    public String codigoVia;
    public String nombreVia;
    public String tipoVia;
    public String cuadra;
    public String lado;
    public String sector;
    public String manzana;
    public String observaciones;
    public String codigoEspecifico;
    public String fechaRegistro;
    public String usuarioRegistro;
    public String nombreAccion;

    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(String fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
 
    public String getUsuarioRegistro() {
        return usuarioRegistro;
    }

    public void setUsuarioRegistro(String usuarioRegistro) {
        this.usuarioRegistro = usuarioRegistro;
    }

    public String getNombreAccion() {
        return nombreAccion;
    }

    public void setNombreAccion(String nombreAccion) {
        this.nombreAccion = nombreAccion;
    }

   
 
   
    

    public int getIdVia() {
        return idVia;
    }

    public int getIdCarga() {
        return idCarga;
    }

    public void setIdCarga(int idCarga) {
        this.idCarga = idCarga;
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

    public String getObservaciones() {
        return observaciones;
    }

    public String getCodigoEspecifico() {
        return codigoEspecifico;
    }

    public void setIdVia(int idVia) {
        this.idVia = idVia;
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

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public void setCodigoEspecifico(String codigoEspecifico) {
        this.codigoEspecifico = codigoEspecifico;
    }

}
