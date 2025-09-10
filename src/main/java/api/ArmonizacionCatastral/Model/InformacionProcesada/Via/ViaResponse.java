package api.ArmonizacionCatastral.Model.InformacionProcesada.Via;

public class ViaResponse {

    public int idVia;
    public int idCarga;
    public String codigoVia;
    public String nombreVia;
    public String tipoVia;
    public String cuadra;
    public String lado;
    public String sector;
    public String manzana;
    public String estadoProceso;
    public String fechaRegistro;
    public String usuarioRegistro;
    public boolean estado;
    public String observaciones;
    public int totalCarga;
    public String observacionesResumido;
    public String usuarioMod;
    public String codigoEspecifico;
    public String descripcionHabilitacionUrbana;
    public String observacionesReporte;
    public String nombreEstadoProceso;

    public String getNombreEstadoProceso() {
        return nombreEstadoProceso;
    }

    public void setNombreEstadoProceso(String nombreEstadoProceso) {
        this.nombreEstadoProceso = nombreEstadoProceso;
    }

    public String getObservacionesReporte() {
        return observacionesReporte;
    }

    public void setObservacionesReporte(String observacionesReporte) {
        this.observacionesReporte = observacionesReporte;
    }

    public String getDescripcionHabilitacionUrbana() {
        return descripcionHabilitacionUrbana;
    }

    public void setDescripcionHabilitacionUrbana(String descripcionHabilitacionUrbana) {
        this.descripcionHabilitacionUrbana = descripcionHabilitacionUrbana;
    }

    public String getCodigoEspecifico() {
        return codigoEspecifico;
    }

    public void setCodigoEspecifico(String codigoEspecifico) {
        this.codigoEspecifico = codigoEspecifico;
    }

    public String getUsuarioMod() {
        return usuarioMod;
    }

    public void setUsuarioMod(String usuarioMod) {
        this.usuarioMod = usuarioMod;
    }

    public int getIdVia() {
        return idVia;
    }

    public int getIdCarga() {
        return idCarga;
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

    public String getEstadoProceso() {
        return estadoProceso;
    }

    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public String getUsuarioRegistro() {
        return usuarioRegistro;
    }

    public boolean isEstado() {
        return estado;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public int getTotalCarga() {
        return totalCarga;
    }

    public String getObservacionesResumido() {
        return observacionesResumido;
    }

    public void setIdVia(int idVia) {
        this.idVia = idVia;
    }

    public void setIdCarga(int idCarga) {
        this.idCarga = idCarga;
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

    public void setEstadoProceso(String estadoProceso) {
        this.estadoProceso = estadoProceso;
    }

    public void setFechaRegistro(String fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public void setUsuarioRegistro(String usuarioRegistro) {
        this.usuarioRegistro = usuarioRegistro;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public void setTotalCarga(int totalCarga) {
        this.totalCarga = totalCarga;
    }

    public void setObservacionesResumido(String observacionesResumido) {
        this.observacionesResumido = observacionesResumido;
    }

}
