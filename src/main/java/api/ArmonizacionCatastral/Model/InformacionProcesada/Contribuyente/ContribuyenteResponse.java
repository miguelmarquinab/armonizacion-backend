package api.ArmonizacionCatastral.Model.InformacionProcesada.Contribuyente;

public class ContribuyenteResponse {

    public int idContribuyente;
    public int idCarga;
    public String codigoContribuyente;
    public String nombres;
    public String apellidoPaterno;
    public String apellidoMaterno;
    public String tipoDocumento;
    public String numeroDocumento;
    public String domicilioFiscal;
    public String estadoProceso;
    public String fechaRegistro;
    public String usuarioRegistro;
    public String observaciones;
    public boolean estado;
    public int totalCarga;
    private String genero;
    private String correo;
    private String telefono;
    public String observacionesReporte;
    public String nombreEstadoProceso;
    private String razonSocial;

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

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

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public int getIdContribuyente() {
        return idContribuyente;
    }

    public int getIdCarga() {
        return idCarga;
    }

    public String getCodigoContribuyente() {
        return codigoContribuyente;
    }

    public String getNombres() {
        return nombres;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public String getDomicilioFiscal() {
        return domicilioFiscal;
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

    public String getObservaciones() {
        return observaciones;
    }

    public boolean isEstado() {
        return estado;
    }

    public int getTotalCarga() {
        return totalCarga;
    }

    public void setIdContribuyente(int idContribuyente) {
        this.idContribuyente = idContribuyente;
    }

    public void setIdCarga(int idCarga) {
        this.idCarga = idCarga;
    }

    public void setCodigoContribuyente(String codigoContribuyente) {
        this.codigoContribuyente = codigoContribuyente;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }

    public void setApellidoMaterno(String apellidoMaterno) {
        this.apellidoMaterno = apellidoMaterno;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public void setDomicilioFiscal(String domicilioFiscal) {
        this.domicilioFiscal = domicilioFiscal;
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

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public void setTotalCarga(int totalCarga) {
        this.totalCarga = totalCarga;
    }

}
