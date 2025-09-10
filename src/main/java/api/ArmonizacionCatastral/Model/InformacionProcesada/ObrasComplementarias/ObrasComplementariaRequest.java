 
package api.ArmonizacionCatastral.Model.InformacionProcesada.ObrasComplementarias;

 
public class ObrasComplementariaRequest {
      public int idObraComplementaria;
    public String codigoContribuyente;
    public String codigoPredio;
    public String codigoObrasComplementarias;
    public String descriocionObrasComplementarias;
    public String metraje;
    public String observacion;
    public String usuMod;

    public int getIdObraComplementaria() {
        return idObraComplementaria;
    }

    public void setIdObraComplementaria(int idObraComplementaria) {
        this.idObraComplementaria = idObraComplementaria;
    }

    public String getCodigoContribuyente() {
        return codigoContribuyente;
    }

    public void setCodigoContribuyente(String codigoContribuyente) {
        this.codigoContribuyente = codigoContribuyente;
    }

    public String getCodigoPredio() {
        return codigoPredio;
    }

    public void setCodigoPredio(String codigoPredio) {
        this.codigoPredio = codigoPredio;
    }

    public String getCodigoObrasComplementarias() {
        return codigoObrasComplementarias;
    }

    public void setCodigoObrasComplementarias(String codigoObrasComplementarias) {
        this.codigoObrasComplementarias = codigoObrasComplementarias;
    }

    public String getDescriocionObrasComplementarias() {
        return descriocionObrasComplementarias;
    }

    public void setDescriocionObrasComplementarias(String descriocionObrasComplementarias) {
        this.descriocionObrasComplementarias = descriocionObrasComplementarias;
    }

    public String getMetraje() {
        return metraje;
    }

    public void setMetraje(String metraje) {
        this.metraje = metraje;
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
