package api.ArmonizacionCatastral.Model.InformacionProcesada.habilitacionurbana;

public class HabilitacionUrbanaResponse {

    private int idHabilitacionUrbana;
    private int idCarga;
    private String codigoHabilitacionUrbana;
    private String tipoHabilitacionUrbana;
    private String descripcion;
    private String observaciones;
    private String estadoProceso;
    private String fechaRegistro;
    private String usuarioRegistro;
    private Boolean estado;
    private int totalCarga;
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

    public int getIdHabilitacionUrbana() {
        return idHabilitacionUrbana;
    }

    public int getIdCarga() {
        return idCarga;
    }

    public String getCodigoHabilitacionUrbana() {
        return codigoHabilitacionUrbana;
    }

    public String getTipoHabilitacionUrbana() {
        return tipoHabilitacionUrbana;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getObservaciones() {
        return observaciones;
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

    public Boolean getEstado() {
        return estado;
    }

    public int getTotalCarga() {
        return totalCarga;
    }

    public void setIdHabilitacionUrbana(int idHabilitacionUrbana) {
        this.idHabilitacionUrbana = idHabilitacionUrbana;
    }

    public void setIdCarga(int idCarga) {
        this.idCarga = idCarga;
    }

    public void setCodigoHabilitacionUrbana(String codigoHabilitacionUrbana) {
        this.codigoHabilitacionUrbana = codigoHabilitacionUrbana;
    }

    public void setTipoHabilitacionUrbana(String tipoHabilitacionUrbana) {
        this.tipoHabilitacionUrbana = tipoHabilitacionUrbana;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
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

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public void setTotalCarga(int totalCarga) {
        this.totalCarga = totalCarga;
    }

}
