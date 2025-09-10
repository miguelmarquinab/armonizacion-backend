package api.ArmonizacionCatastral.Model.InformacionProcesada.construcciones;

public class ConstruccionesRequest {

    public int idConstruccion;
    public int idCarga;
    public String codigoLote;
    public String codigoContribuyente;
    public String codigoPredio;
    public String nivel;
    public String anioConstruccion;
    public String clasificacion;
    public String materialPredominante;
    public String estadoConservacion;
    public String categoriaMurosColumnas;
    public String categoriaTechos;
    public String categoriaPisos;
    public String categoriaPuertasVentanas;
    public String categoriaRevestimientos;
    public String categoriaBanios;
    public String categoriaInstalaciones;
    public String areaConstruidaPropia;
    public String areaConstruidaComun;
    public String valorUnitario;
    public String valorIncremento;
    public String porcentajeDepreciacion;
    public String valorTotalNivel;
    public String porcentajeAreaComun;
    public String usuMod;
    public String observaciones;

    public String getObservaciones() {
        return observaciones;
    }

    public int getIdConstruccion() {
        return idConstruccion;
    }

    public int getIdCarga() {
        return idCarga;
    }

    public String getCodigoLote() {
        return codigoLote;
    }

    public String getCodigoContribuyente() {
        return codigoContribuyente;
    }

    public String getCodigoPredio() {
        return codigoPredio;
    }

    public String getNivel() {
        return nivel;
    }

    public String getAnioConstruccion() {
        return anioConstruccion;
    }

    public String getClasificacion() {
        return clasificacion;
    }

    public String getMaterialPredominante() {
        return materialPredominante;
    }

    public String getEstadoConservacion() {
        return estadoConservacion;
    }

    public String getCategoriaMurosColumnas() {
        return categoriaMurosColumnas;
    }

    public String getCategoriaTechos() {
        return categoriaTechos;
    }

    public String getCategoriaPisos() {
        return categoriaPisos;
    }

    public String getCategoriaPuertasVentanas() {
        return categoriaPuertasVentanas;
    }

    public String getCategoriaRevestimientos() {
        return categoriaRevestimientos;
    }

    public String getCategoriaBanios() {
        return categoriaBanios;
    }

    public String getCategoriaInstalaciones() {
        return categoriaInstalaciones;
    }

    public String getAreaConstruidaPropia() {
        return areaConstruidaPropia;
    }

    public String getAreaConstruidaComun() {
        return areaConstruidaComun;
    }

    public String getValorUnitario() {
        return valorUnitario;
    }

    public String getValorIncremento() {
        return valorIncremento;
    }

    public String getPorcentajeDepreciacion() {
        return porcentajeDepreciacion;
    }

    public String getValorTotalNivel() {
        return valorTotalNivel;
    }

    public String getPorcentajeAreaComun() {
        return porcentajeAreaComun;
    }

    public String getUsuMod() {
        return usuMod;
    }

}
