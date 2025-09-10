package api.ArmonizacionCatastral.Model.InformacionProcesada;

public class ConsolidadoTotalRegistros {

    public int cantidad_registros;
    public String tipo_tabla;

    public int getCantidad_registros() {
        return cantidad_registros;
    }

    public void setCantidad_registros(int cantidad_registros) {
        this.cantidad_registros = cantidad_registros;
    }

    public String getTipo_tabla() {
        return tipo_tabla;
    }

    public void setTipo_tabla(String tipo_tabla) {
        this.tipo_tabla = tipo_tabla;
    }

}
