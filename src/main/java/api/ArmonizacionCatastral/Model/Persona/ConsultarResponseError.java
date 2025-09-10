 
package api.ArmonizacionCatastral.Model.Persona;

import com.fasterxml.jackson.annotation.JsonProperty;

 
public class ConsultarResponseError {
    @JsonProperty("return")
    private ReturnError returno;

    public ReturnError getReturno() {
        return returno;
    }

    public void setReturno(ReturnError returno) {
        this.returno = returno;
    }

    
}
