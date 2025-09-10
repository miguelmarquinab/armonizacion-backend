 
package api.ArmonizacionCatastral.Security.Filter;

import api.ArmonizacionCatastral.Security.JwtTokenUtil;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class JwtFilter implements Filter {

    @Autowired
    private JwtTokenUtil jwtTokenUtil;

    private static final Set<String> EXCLUDE_URL_PATTERNS = new HashSet<>();

    static {

        //EXCLUDE_URL_PATTERNS.add("/usuario/listar");
        EXCLUDE_URL_PATTERNS.add("/usuario/validar");
        EXCLUDE_URL_PATTERNS.add("/persona/listarPersonasNaturales");
        EXCLUDE_URL_PATTERNS.add("/persona/listarPersonasNaturalesLegales");
        EXCLUDE_URL_PATTERNS.add("/persona/listarPersonasJuridicas");
        EXCLUDE_URL_PATTERNS.add("^/swagger-ui/.*");
        EXCLUDE_URL_PATTERNS.add("/v3/api-docs/swagger-config");
        EXCLUDE_URL_PATTERNS.add("/v3/api-docs");

    }

    private boolean isExcludedUrl(HttpServletRequest request) {
        String path = request.getRequestURI();
        return EXCLUDE_URL_PATTERNS.stream()
                .anyMatch(pattern -> path.matches(pattern));
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;

        if ("OPTIONS".equalsIgnoreCase(httpRequest.getMethod())) {
            chain.doFilter(request, response);
            return;
        }

        if (isExcludedUrl(httpRequest)) {
            chain.doFilter(request, response);
            return;
        }

        String tokenHeader = httpRequest.getHeader("Authorization");
        if (tokenHeader == null || !tokenHeader.startsWith("Bearer ")) {
            ((HttpServletResponse) response).sendError(HttpServletResponse.SC_UNAUTHORIZED, "Unauthorized");
            return;
        }

        String token = tokenHeader.substring(7);
        if (!jwtTokenUtil.validateToken(token)) {
            ((HttpServletResponse) response).sendError(HttpServletResponse.SC_UNAUTHORIZED, "Unauthorized");
            return;
        }

        chain.doFilter(request, response);
    }
}
