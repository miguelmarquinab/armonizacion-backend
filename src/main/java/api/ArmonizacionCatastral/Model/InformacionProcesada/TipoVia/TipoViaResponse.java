package api.ArmonizacionCatastral.Model.InformacionProcesada.TipoVia;

public class TipoViaResponse {

    public int idTipoViaCarga;
    public int idCarga;
    public String tipoVia;
    public String estadoProceso;
    public String fechaRegistro;
    public String usuarioRegistro;
    public boolean estado;
    public String observaciones;
    public int totalCarga;
    public String observacionesResumido;
    public String codigoEspecifico;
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
    public String observacionesReporte;

    public String getCodigoEspecifico() {
        return codigoEspecifico;
    }

    public void setCodigoEspecifico(String codigoEspecifico) {
        this.codigoEspecifico = codigoEspecifico;
    }

    public int getIdTipoViaCarga() {
        return idTipoViaCarga;
    }

    public int getIdCarga() {
        return idCarga;
    }

    public String getTipoVia() {
        return tipoVia;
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

    public void setIdTipoViaCarga(int idTipoViaCarga) {
        this.idTipoViaCarga = idTipoViaCarga;
    }

    public void setIdCarga(int idCarga) {
        this.idCarga = idCarga;
    }

    public void setTipoVia(String tipoVia) {
        this.tipoVia = tipoVia;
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
