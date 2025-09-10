package api.ArmonizacionCatastral.Excepciones;

public class BadRequest400  extends Exception400{
	public BadRequest400(String error) {
		super(error);
	}
}