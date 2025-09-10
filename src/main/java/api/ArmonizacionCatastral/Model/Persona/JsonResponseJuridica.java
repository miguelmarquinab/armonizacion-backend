package api.ArmonizacionCatastral.Model.Persona;

public class JsonResponseJuridica {
	private int code;
    private String mensaje;
    private ResponseDataJuridica data;
    
	  
	
	public int getCode() {
		return code;
	}



	public String getMensaje() {
		return mensaje;
	}



	public ResponseDataJuridica getData() {
		return data;
	}



	public void setCode(int code) {
		this.code = code;
	}



	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}



	public void setData(ResponseDataJuridica data) {
		this.data = data;
	}



	public JsonResponseJuridica() {
		 
	}
}
