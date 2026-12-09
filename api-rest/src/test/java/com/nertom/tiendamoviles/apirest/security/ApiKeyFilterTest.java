package com.nertom.tiendamoviles.apirest.security;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockFilterChain;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;

@DisplayName("Filtro de seguridad: X-API-Key")
public class ApiKeyFilterTest {

    private static final String VALID_KEY = "test-key";

    private ApiKeyFilter apiKeyFilter;
    private MockHttpServletRequest request;
    private MockHttpServletResponse response;
    private MockFilterChain filterChain;

    @BeforeEach
    void setUp() {
        apiKeyFilter = new ApiKeyFilter(VALID_KEY);
        request = new MockHttpServletRequest("GET", "/phones");
        response = new MockHttpServletResponse();
        filterChain = new MockFilterChain();
    }

    @Test
    @DisplayName("Sin cabecera devuelve 401")
    void doFilter_sinKey_401() throws Exception {
        apiKeyFilter.doFilter(request, response, filterChain);

        assertEquals(401, response.getStatus());
        assertEquals("Falta la cabecera X-API-Key", response.getErrorMessage());
        assertNull(filterChain.getRequest());
    }

    @Test
    @DisplayName("Con key incorrecta devuelve 403")
    void doFilter_keyIncorrecta_403() throws Exception {
        request.addHeader("X-API-Key", "key-inventada");

        apiKeyFilter.doFilter(request, response, filterChain);

        assertEquals(403, response.getStatus());
        assertEquals("La X-API-Key no es válida", response.getErrorMessage());
        assertNull(filterChain.getRequest());
    }

    @Test
    @DisplayName("Con key correcta deja pasar la petición")
    void doFilter_keyCorrecta_200() throws Exception {
        request.addHeader("X-API-Key", VALID_KEY);

        apiKeyFilter.doFilter(request, response, filterChain);

        assertNotNull(filterChain.getRequest());
        assertEquals(200, response.getStatus());
    }
}
