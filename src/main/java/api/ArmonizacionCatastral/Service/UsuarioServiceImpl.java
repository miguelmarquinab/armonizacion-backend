package api.ArmonizacionCatastral.Service;

import api.ArmonizacionCatastral.Excepciones.BadRequest400;
import api.ArmonizacionCatastral.Model.Usuario.UsuarioFilter;
import api.ArmonizacionCatastral.Model.Usuario.UsuarioResponse;
import api.ArmonizacionCatastral.Model.Usuario.UsuarioUpdateRequest;
import api.ArmonizacionCatastral.Model.Usuario.UsuarioValidar;
import api.ArmonizacionCatastral.Model.Usuario.UsuarioRestablecer;
import api.ArmonizacionCatastral.Repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import api.ArmonizacionCatastral.Model.Usuario.UsuarioRequest;
import api.ArmonizacionCatastral.Security.JwtTokenUtil;
import api.ArmonizacionCatastral.Security.Argon2Util;

import java.util.List;

@Service
public class UsuarioServiceImpl implements IUsuarioService {

    @Autowired
    private JwtTokenUtil jwtTokenUtil;

    @Autowired
    private Argon2Util argon2Util;

    @Autowired
    private UsuarioRepository repository;

    @Override
    public void registrarUsuario(UsuarioRequest mantenimientoDTO) {
        repository.registrarUsuario(mantenimientoDTO);
    }

    @Override
    public void restablecerUsuario(UsuarioRestablecer mantenimientoDTO) {
        repository.restablecerUsuario(mantenimientoDTO);
    }

    @Override
    public void actualizarUsuario(UsuarioUpdateRequest mantenimientoDTO) {
        repository.actualizarUsuario(mantenimientoDTO);
    }

    @Override
    public void actualizarUsuarioEstado(UsuarioRequest mantenimientoDTO) {
        repository.actualizarUsuarioEstado(mantenimientoDTO);
    }

    @Override
    public List<UsuarioResponse> listarUsuario(UsuarioFilter filtrosBusqueda) {
        return repository.listarUsuario(filtrosBusqueda);
    }

    @Override
    public UsuarioResponse listarUsuarioEntity(UsuarioFilter filtrosBusqueda) {
        return repository.listarUsuarioEntity(filtrosBusqueda);
    }

    @Override
    public UsuarioResponse listarUsuarioValidar(UsuarioValidar filtrosBusqueda) {
        //System.out.println("contraseña cod: "+argon2Util.encodePassword(filtrosBusqueda.getContrasenia()));
        UsuarioResponse resultado = repository.listarUsuarioValidar(filtrosBusqueda);
        System.out.println(""+resultado);
        if (resultado == null) {
            throw new BadRequest400("No hay registros de una cuenta con este correo electrónico");
        }
        //Validar contraseñas Argon2
        if (!(argon2Util.validatePassword(filtrosBusqueda.contrasenia, resultado.getContrasenia()))) {
            throw new BadRequest400("Contraseña no Valida");
        }

        // Generar token JWT
        String token = jwtTokenUtil.generateToken(resultado.getUsuario());
        resultado.setTokenJWT(token);
        return resultado;
    }

    @Override
    public UsuarioResponse validarUsuarioJWT(String cdoigoUsuario) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
