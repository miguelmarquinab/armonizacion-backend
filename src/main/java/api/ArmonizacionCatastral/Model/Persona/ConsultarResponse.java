package api.ArmonizacionCatastral.Model.Persona;

import com.fasterxml.jackson.annotation.JsonProperty;


public class ConsultarResponse {

    @JsonProperty("return")
    private Return returno;

    public Return getReturno() {
        return returno;
    }

    public void setReturno(Return returno) {
        this.returno = returno;
    }

}
