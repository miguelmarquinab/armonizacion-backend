/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package api.ArmonizacionCatastral.Model.InformacionProcesada.MaestroObrasComplementarias;

public class MaestroObrasComplementariasGeneralResponse {

    public int idObrasComplementarias;
    public int idCarga;
    public int totalCarga;
    public String codigoObrasComplementariasMaestro;
    public String descripcionObrasComplementariasMaestro;
    public String unidadMedida;
    public String valorObra;
    public String observacion;
    public String observacionReporte;
    public String usuMod;
    private String observaciones;
    private String estadoProceso;
    private String fechaRegistro;
    private String usuarioRegistro;
    private Boolean estado;
    private String nombreEstadoProceso;
private String nombreEstado ;

    public int getTotalCarga() {
        return totalCarga;
    }

    public void setTotalCarga(int totalCarga) {
        this.totalCarga = totalCarga;
    }

    public String getObservacionReporte() {
        return observacionReporte;
    }

    public void setObservacionReporte(String observacionReporte) {
        this.observacionReporte = observacionReporte;
    }

    public String getNombreEstado() {
        return nombreEstado;
    }

    public void setNombreEstado(String nombreEstado) {
        this.nombreEstado = nombreEstado;
    }


    public String getNombreEstadoProceso() {
        return nombreEstadoProceso;
    }

    public void setNombreEstadoProceso(String nombreEstadoProceso) {
        this.nombreEstadoProceso = nombreEstadoProceso;
    }
    
    
    
    
    
    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getEstadoProceso() {
        return estadoProceso;
    }

    public void setEstadoProceso(String estadoProceso) {
        this.estadoProceso = estadoProceso;
    }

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

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public int getIdCarga() {
        return idCarga;
    }

    public void setIdCarga(int idCarga) {
        this.idCarga = idCarga;
    }

    public int getIdObrasComplementarias() {
        return idObrasComplementarias;
    }

    public void setIdObrasComplementarias(int idObrasComplementarias) {
        this.idObrasComplementarias = idObrasComplementarias;
    }

    public String getCodigoObrasComplementariasMaestro() {
        return codigoObrasComplementariasMaestro;
    }

    public void setCodigoObrasComplementariasMaestro(String codigoObrasComplementariasMaestro) {
        this.codigoObrasComplementariasMaestro = codigoObrasComplementariasMaestro;
    }

    public String getDescripcionObrasComplementariasMaestro() {
        return descripcionObrasComplementariasMaestro;
    }

    public void setDescripcionObrasComplementariasMaestro(String descripcionObrasComplementariasMaestro) {
        this.descripcionObrasComplementariasMaestro = descripcionObrasComplementariasMaestro;
    }

    public String getUnidadMedida() {
        return unidadMedida;
    }

    public void setUnidadMedida(String unidadMedida) {
        this.unidadMedida = unidadMedida;
    }

    public String getValorObra() {
        return valorObra;
    }

    public void setValorObra(String valorObra) {
        this.valorObra = valorObra;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public String getUsuMod() {
        return usuMod;
    }

    public void setUsuMod(String usuMod) {
        this.usuMod = usuMod;
    }

}
