package api.ArmonizacionCatastral.Model.InformacionProcesada.TipoDocumentoIdentidad;

public class TipoDocumentoIdentidadResponse {

    public int idTipodocCarga;
    public int idCarga;
    public String tipoDocumento;
    public String estadoProceso;
    public String fechaRegistro;
    public String usuarioRegistro;
    public boolean estado;
    public String observaciones;
    public int totalCarga;
    public String observacionesResumido;
    public String observacionesReporte;
    public String nombreEstadoProceso;

    public String getObservacionesReporte() {
        return observacionesReporte;
    }

    public void setObservacionesReporte(String observacionesReporte) {
        this.observacionesReporte = observacionesReporte;
    }

    public String getNombreEstadoProceso() {
        return nombreEstadoProceso;
    }

    public void setNombreEstadoProceso(String nombreEstadoProceso) {
        this.nombreEstadoProceso = nombreEstadoProceso;
    }

    
    public int getIdTipodocCarga() {
        return idTipodocCarga;
    }

    public int getIdCarga() {
        return idCarga;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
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

    public void setIdTipodocCarga(int idTipodocCarga) {
        this.idTipodocCarga = idTipodocCarga;
    }

    public void setIdCarga(int idCarga) {
        this.idCarga = idCarga;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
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
