package api.ArmonizacionCatastral.Model.Persona;

public class JsonResponse {
	private int code;
    private String mensaje;
    private ResponseData data;
    
	public int getCode() {
		return code;
	}
	public String getMensaje() {
		return mensaje;
	}
	public ResponseData getData() {
		return data;
	}
	public void setCode(int code) {
		this.code = code;
	}
	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}
	public void setData(ResponseData data) {
		this.data = data;
	}
	
	public JsonResponse() {
		 
	}
}
