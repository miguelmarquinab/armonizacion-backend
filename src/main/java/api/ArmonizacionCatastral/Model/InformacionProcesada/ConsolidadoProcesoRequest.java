/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package api.ArmonizacionCatastral.Model.InformacionProcesada;

/**
 *
 * @author lizpr
 */
public class ConsolidadoProcesoRequest {
    public int idCarga;
    public int idRegistro;
    public String codigoContribuyente;
    public String numeroDocumento;
    public String apellidoPaterno;
    public String apellidoMaterno;
    public String nombres;
     //public String razonSocial;
    public String codigoPredio;
    public String codigoVia;
    public String tipoVia;
    public String nombreVia;
    public String estadoProcesoVia;
    public String codigoHabilitacionUrbana;
    public String tipoHabilitacionUrbana;
    public String descripcion;
    public String estadoHabilitacionUrbana;
    public String codigoHu_Predio;
    public String descripcionHu_Predio;
    public String manzana;
    public String lote;
    public String numero;
    public String interior;
    public String codhaburbmzlt;
    public String huvianumero;
    public String condicionPredio;
    public String fechaAdquisicion;
    public String codigoUso;
    public String descripcionUso;
    public String tipoPredio;
    public String condicionPropietario;
    public String porcentajeCondomino;
    public String areaTerreno;
    public String areaTerrenoComun;
    public String arancel;
    public String valorTerreno;
    public String areaConstruida;
    public String areaConstruidaComun;
    public String valorCreaConstruida;
    public String valorCtrasInstalaciones;
    public String valorPredio;
    public Double valor_a_comparar_areaconstrucciones;
    public String ubicado_huvianumero;
    public String ubicado_humanzanalote;
    public int totalCarga;

    public String codigocatastral;
    public String codigo_hu_manzana_lote;
    public String codigo_hu_via_numero;
    public String codigocatastral_nuevo;

//    public String getRazonSocial() {
//        return razonSocial;
//    }

//    public void setRazonSocial(String razonSocial) {
//        this.razonSocial = razonSocial;
//    }

    public String getCodigocatastral_nuevo() {
        return codigocatastral_nuevo;
    }

    public void setCodigocatastral_nuevo(String codigocatastral_nuevo) {
        this.codigocatastral_nuevo = codigocatastral_nuevo;
    }

    public String getCodigocatastral() {
        return codigocatastral;
    }

    public void setCodigocatastral(String codigocatastral) {
        this.codigocatastral = codigocatastral;
    }

    public String getCodigo_hu_manzana_lote() {
        return codigo_hu_manzana_lote;
    }

    public void setCodigo_hu_manzana_lote(String codigo_hu_manzana_lote) {
        this.codigo_hu_manzana_lote = codigo_hu_manzana_lote;
    }

    public String getCodigo_hu_via_numero() {
        return codigo_hu_via_numero;
    }

    public void setCodigo_hu_via_numero(String codigo_hu_via_numero) {
        this.codigo_hu_via_numero = codigo_hu_via_numero;
    }


    public int getIdCarga() {
        return idCarga;
    }

    public void setIdCarga(int idCarga) {
        this.idCarga = idCarga;
    }

    public int getIdRegistro() {
        return idRegistro;
    }

    public void setIdRegistro(int idRegistro) {
        this.idRegistro = idRegistro;
    }

    public String getCodigoContribuyente() {
        return codigoContribuyente;
    }

    public void setCodigoContribuyente(String codigoContribuyente) {
        this.codigoContribuyente = codigoContribuyente;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }

    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public void setApellidoMaterno(String apellidoMaterno) {
        this.apellidoMaterno = apellidoMaterno;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getCodigoPredio() {
        return codigoPredio;
    }

    public void setCodigoPredio(String codigoPredio) {
        this.codigoPredio = codigoPredio;
    }

    public String getCodigoVia() {
        return codigoVia;
    }

    public void setCodigoVia(String codigoVia) {
        this.codigoVia = codigoVia;
    }

    public String getTipoVia() {
        return tipoVia;
    }

    public void setTipoVia(String tipoVia) {
        this.tipoVia = tipoVia;
    }

    public String getNombreVia() {
        return nombreVia;
    }

    public void setNombreVia(String nombreVia) {
        this.nombreVia = nombreVia;
    }

    public String getEstadoProcesoVia() {
        return estadoProcesoVia;
    }

    public void setEstadoProcesoVia(String estadoProcesoVia) {
        this.estadoProcesoVia = estadoProcesoVia;
    }

    public String getCodigoHabilitacionUrbana() {
        return codigoHabilitacionUrbana;
    }

    public void setCodigoHabilitacionUrbana(String codigoHabilitacionUrbana) {
        this.codigoHabilitacionUrbana = codigoHabilitacionUrbana;
    }

    public String getTipoHabilitacionUrbana() {
        return tipoHabilitacionUrbana;
    }

    public void setTipoHabilitacionUrbana(String tipoHabilitacionUrbana) {
        this.tipoHabilitacionUrbana = tipoHabilitacionUrbana;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEstadoHabilitacionUrbana() {
        return estadoHabilitacionUrbana;
    }

    public void setEstadoHabilitacionUrbana(String estadoHabilitacionUrbana) {
        this.estadoHabilitacionUrbana = estadoHabilitacionUrbana;
    }

    public String getCodigoHu_Predio() {
        return codigoHu_Predio;
    }

    public void setCodigoHu_Predio(String codigoHu_Predio) {
        this.codigoHu_Predio = codigoHu_Predio;
    }

    public String getDescripcionHu_Predio() {
        return descripcionHu_Predio;
    }

    public void setDescripcionHu_Predio(String descripcionHu_Predio) {
        this.descripcionHu_Predio = descripcionHu_Predio;
    }

    public String getManzana() {
        return manzana;
    }

    public void setManzana(String manzana) {
        this.manzana = manzana;
    }

    public String getLote() {
        return lote;
    }

    public void setLote(String lote) {
        this.lote = lote;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getInterior() {
        return interior;
    }

    public void setInterior(String interior) {
        this.interior = interior;
    }

    public String getCodhaburbmzlt() {
        return codhaburbmzlt;
    }

    public void setCodhaburbmzlt(String codhaburbmzlt) {
        this.codhaburbmzlt = codhaburbmzlt;
    }

    public String getHuvianumero() {
        return huvianumero;
    }

    public void setHuvianumero(String huvianumero) {
        this.huvianumero = huvianumero;
    }

    public String getCondicionPredio() {
        return condicionPredio;
    }

    public void setCondicionPredio(String condicionPredio) {
        this.condicionPredio = condicionPredio;
    }

    public String getFechaAdquisicion() {
        return fechaAdquisicion;
    }

    public void setFechaAdquisicion(String fechaAdquisicion) {
        this.fechaAdquisicion = fechaAdquisicion;
    }

    public String getCodigoUso() {
        return codigoUso;
    }

    public void setCodigoUso(String codigoUso) {
        this.codigoUso = codigoUso;
    }

    public String getDescripcionUso() {
        return descripcionUso;
    }

    public void setDescripcionUso(String descripcionUso) {
        this.descripcionUso = descripcionUso;
    }

    public String getTipoPredio() {
        return tipoPredio;
    }

    public void setTipoPredio(String tipoPredio) {
        this.tipoPredio = tipoPredio;
    }

    public String getCondicionPropietario() {
        return condicionPropietario;
    }

    public void setCondicionPropietario(String condicionPropietario) {
        this.condicionPropietario = condicionPropietario;
    }

    public String getPorcentajeCondomino() {
        return porcentajeCondomino;
    }

    public void setPorcentajeCondomino(String porcentajeCondomino) {
        this.porcentajeCondomino = porcentajeCondomino;
    }

    public String getAreaTerreno() {
        return areaTerreno;
    }

    public void setAreaTerreno(String areaTerreno) {
        this.areaTerreno = areaTerreno;
    }

    public String getAreaTerrenoComun() {
        return areaTerrenoComun;
    }

    public void setAreaTerrenoComun(String areaTerrenoComun) {
        this.areaTerrenoComun = areaTerrenoComun;
    }

    public String getArancel() {
        return arancel;
    }

    public void setArancel(String arancel) {
        this.arancel = arancel;
    }

    public String getValorTerreno() {
        return valorTerreno;
    }

    public void setValorTerreno(String valorTerreno) {
        this.valorTerreno = valorTerreno;
    }

    public String getAreaConstruida() {
        return areaConstruida;
    }

    public void setAreaConstruida(String areaConstruida) {
        this.areaConstruida = areaConstruida;
    }

    public String getAreaConstruidaComun() {
        return areaConstruidaComun;
    }

    public void setAreaConstruidaComun(String areaConstruidaComun) {
        this.areaConstruidaComun = areaConstruidaComun;
    }

    public String getValorCreaConstruida() {
        return valorCreaConstruida;
    }

    public void setValorCreaConstruida(String valorCreaConstruida) {
        this.valorCreaConstruida = valorCreaConstruida;
    }

    public String getValorCtrasInstalaciones() {
        return valorCtrasInstalaciones;
    }

    public void setValorCtrasInstalaciones(String valorCtrasInstalaciones) {
        this.valorCtrasInstalaciones = valorCtrasInstalaciones;
    }

    public String getValorPredio() {
        return valorPredio;
    }

    public void setValorPredio(String valorPredio) {
        this.valorPredio = valorPredio;
    }

    public Double getValor_a_comparar_areaconstrucciones() {
        return valor_a_comparar_areaconstrucciones;
    }

    public void setValor_a_comparar_areaconstrucciones(Double valor_a_comparar_areaconstrucciones) {
        this.valor_a_comparar_areaconstrucciones = valor_a_comparar_areaconstrucciones;
    }

    public String getUbicado_huvianumero() {
        return ubicado_huvianumero;
    }

    public void setUbicado_huvianumero(String ubicado_huvianumero) {
        this.ubicado_huvianumero = ubicado_huvianumero;
    }

    public String getUbicado_humanzanalote() {
        return ubicado_humanzanalote;
    }

    public void setUbicado_humanzanalote(String ubicado_humanzanalote) {
        this.ubicado_humanzanalote = ubicado_humanzanalote;
    }

    public int getTotalCarga() {
        return totalCarga;
    }

    public void setTotalCarga(int totalCarga) {
        this.totalCarga = totalCarga;
    }




}
