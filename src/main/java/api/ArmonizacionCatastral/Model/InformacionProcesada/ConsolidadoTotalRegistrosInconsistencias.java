package api.ArmonizacionCatastral.Model.InformacionProcesada;

public class ConsolidadoTotalRegistrosInconsistencias {

    public int cantidad_registros;
    public String tipo_tabla;
    public String columna_validada;
    public String tipo_validacion;

    public String getColumna_validada() {
        return columna_validada;
    }

    public void setColumna_validada(String columna_validada) {
        this.columna_validada = columna_validada;
    }

    public String getTipo_validacion() {
        return tipo_validacion;
    }

    public void setTipo_validacion(String tipo_validacion) {
        this.tipo_validacion = tipo_validacion;
    }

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
