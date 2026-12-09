package com.nertom.tiendamoviles.apirest.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.cors.CorsUtils;
import org.springframework.web.filter.OncePerRequestFilter;

/**
 * Filtro que valida la cabecera X-API-Key en cada petición
 * Comprara la key recibida en "${security.api-key}"
 * Sin header - 401 / Key incorrecta - 403 / Key correcta - la petición pasa
 */
@Component
public class ApiKeyFilter extends OncePerRequestFilter {

    private static final String API_KEY_HEADER = "X-API-Key";

    private final String apiKey;

    public ApiKeyFilter(@Value("${security.api-key}") String apiKey) {
        this.apiKey = apiKey;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        String requestApiKey = request.getHeader(API_KEY_HEADER);

        // Sin header - 401
        if (requestApiKey == null || requestApiKey.isBlank()) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Falta la cabecera X-API-Key");
            return;
        }

        // Key incorrecta - 403
        if (!apiKey.equals(requestApiKey)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "La X-API-Key no es válida");
            return;
        }

        // Key correcta - la petición pasa
        filterChain.doFilter(request, response);
    }

    // Deja pasar sin key el OPTIONS de CORS, las rutas de Swagger y h2-consola
    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String path = request.getRequestURI();
        return CorsUtils.isPreFlightRequest(request)
                || path.startsWith("/v3/api-docs")
                || path.startsWith("/swagger-ui")
                || path.startsWith("/h2-console");
    }
}
