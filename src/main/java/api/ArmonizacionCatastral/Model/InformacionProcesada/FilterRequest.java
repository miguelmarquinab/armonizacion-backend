package api.ArmonizacionCatastral.Model.InformacionProcesada;

public class FilterRequest {

    public int idCarga;
    public int idTipoValidacion;
    public String estadoProceso;
    public int numeroPagina;
    public int tamanioPagina;
    public String filtroBusqueda;
    public String valorBusqueda;
    public String usuarioAsignacion;

    public int getIdCarga() {
        return idCarga;
    }

    public int getIdTipoValidacion() {
        return idTipoValidacion;
    }

    public String getEstadoProceso() {
        return estadoProceso;
    }

    public int getNumeroPagina() {
        return numeroPagina;
    }

    public int getTamanioPagina() {
        return tamanioPagina;
    }

    public String getFiltroBusqueda() {
        return filtroBusqueda;
    }

    public String getValorBusqueda() {
        return valorBusqueda;
    }

    public String getUsuarioAsignacion() {
        return usuarioAsignacion;
    }

    public void setEstadoProceso(String estadoProceso) {
        this.estadoProceso = estadoProceso;
    }

    public void setIdCarga(int idCarga) {
        this.idCarga = idCarga;
    }

    public void setIdTipoValidacion(int idTipoValidacion) {
        this.idTipoValidacion = idTipoValidacion;
    }

    public void setNumeroPagina(int numeroPagina) {
        this.numeroPagina = numeroPagina;
    }

    public void setTamanioPagina(int tamanioPagina) {
        this.tamanioPagina = tamanioPagina;
    }

    public void setFiltroBusqueda(String filtroBusqueda) {
        this.filtroBusqueda = filtroBusqueda;
    }

    public void setValorBusqueda(String valorBusqueda) {
        this.valorBusqueda = valorBusqueda;
    }

    public void setUsuarioAsignacion(String usuarioAsignacion) {
        this.usuarioAsignacion = usuarioAsignacion;
    }

    

}
