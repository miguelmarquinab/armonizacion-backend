package api.ArmonizacionCatastral.Model.Respuesta;

import org.springframework.http.HttpStatus;

  

public class RespuestaApi <T>  {
	private Boolean success;
	private String mensaje;
	private T data;
	
	public Boolean getSuccess() {
		return success;
	}

	public String getMensaje() {
		return mensaje;
	}

	public T getData() {
		return data;
	}

	public void setSuccess(Boolean success) {
		this.success = success;
	}

	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}

	public void setData(T data) {
		this.data = data;
	}

	public RespuestaApi() {}

	public RespuestaApi(Boolean success,String mensaje , T data) {
		this.data = data;
		this.mensaje = mensaje;
		this.success = success;
	}
	
	public static RespuestaApi error(Object object){
		return new RespuestaApi(   false, null,object);
	}
	 
	
}
