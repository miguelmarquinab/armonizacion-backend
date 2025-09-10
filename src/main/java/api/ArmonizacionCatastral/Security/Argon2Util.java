package api.ArmonizacionCatastral.Security;

import org.springframework.security.crypto.argon2.Argon2PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * Utilidad para la codificación y validación de contraseñas usando Argon2.
 * @author kvicente
 */
@Component
public class Argon2Util {
    
    private final Argon2PasswordEncoder arg2 = new Argon2PasswordEncoder(16, 32, 1, 60000, 10);
    
     /**
     * Codifica la contraseña proporcionada usando Argon2.
     *
     * @param password La contraseña a codificar.
     * @return La contraseña codificada.
     */
    public String encodePassword(String password){
        return arg2.encode(password);
    }
    
    /**
     * Valida si la contraseña proporcionada coincide con la versión codificada.
     *
     * @param password La contraseña a validar.
     * @param passwordEncoded La contraseña codificada para comparar.
     * @return true si las contraseñas coinciden, false en caso contrario.
     */
    public boolean validatePassword(String password, String passwordEncoded) {
        try {
            return arg2.matches(password, passwordEncoded);
        } catch (Exception e) {
            return false;
        }
    }
}
