package com.nertom.tiendamoviles.apirest.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import com.nertom.tiendamoviles.apirest.dto.ErrorDTO;
import com.nertom.tiendamoviles.domain.exception.BrandNotFoundException;
import com.nertom.tiendamoviles.domain.exception.PhoneAlreadyExistsException;
import com.nertom.tiendamoviles.domain.exception.PhoneNotFoundException;
import com.nertom.tiendamoviles.domain.exception.StorageOptionNotFoundException;
import jakarta.validation.ConstraintViolationException;
import java.util.Set;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@DisplayName("Manejo global de errores")
public class GlobalExceptionHandlerTest {

    private GlobalExceptionHandler handler;

    @BeforeEach
    void setUp() {
        handler = new GlobalExceptionHandler();
    }

    // ERROR 400 - BAD REQUEST

    @Test
    @DisplayName("400 - Parámetro fuera de rango")
    void handleConstraintViolation_400() {
        ResponseEntity<ErrorDTO> response = handler.handleConstraintViolation(
                new ConstraintViolationException("getPhoneList.size: debe ser menor que o igual a 100", Set.of()));

        assertEquals(400, response.getStatusCode().value());

        ErrorDTO body = response.getBody();
        assertNotNull(body);
        assertEquals(400, body.getCode());
        assertEquals("getPhoneList.size: debe ser menor que o igual a 100", body.getMessage());
        assertNotNull(body.getTimestamp());
    }

    @Test
    @DisplayName("400 - Parámetro con tipo incorrecto")
    void handleTypeMismatch_400() {
        ResponseEntity<ErrorDTO> response = handler.handleTypeMismatch(
                new MethodArgumentTypeMismatchException("abc", Integer.class, "page", null, null));

        assertEquals(400, response.getStatusCode().value());

        ErrorDTO body = response.getBody();
        assertNotNull(body);
        assertEquals(400, body.getCode());
        assertEquals("Valor no válido para el parámetro page", body.getMessage());
        assertNotNull(body.getTimestamp());
    }

    @Test
    @DisplayName("400 - Marca fuera del listado")
    void handleBrandNotFound_devuelve400() {
        ResponseEntity<ErrorDTO> response = handler.handleBadRequest(new BrandNotFoundException("Nokia"));

        assertEquals(400, response.getStatusCode().value());

        ErrorDTO body = response.getBody();
        assertNotNull(body);
        assertEquals(400, body.getCode());
        assertEquals("Marca no encontrada en el listado: Nokia", body.getMessage());
        assertNotNull(body.getTimestamp());
    }

    // ERROR 404 - NOT FOUND

    @Test
    @DisplayName("404 - Teléfono inexistente")
    void handlePhoneNotFound_404() {
        ResponseEntity<ErrorDTO> response = handler.handleNotFound(new PhoneNotFoundException("999"));

        assertEquals(404, response.getStatusCode().value());

        ErrorDTO body = response.getBody();
        assertNotNull(body);
        assertEquals(404, body.getCode());
        assertEquals("Teléfono no encontrado con id 999", body.getMessage());
        assertNotNull(body.getTimestamp());
    }

    @Test
    @DisplayName("404 - Almacenamiento inexistente")
    void handleStorageOptionNotFound_404() {
        ResponseEntity<ErrorDTO> response = handler.handleNotFound(new StorageOptionNotFoundException("1", "1 TB"));

        assertEquals(404, response.getStatusCode().value());

        ErrorDTO body = response.getBody();
        assertNotNull(body);
        assertEquals(404, body.getCode());
        assertEquals("Teléfono id 1: almacenamiento 1 TB no encontrado", body.getMessage());
        assertNotNull(body.getTimestamp());
    }

    @Test
    @DisplayName("404 - Ruta inexistente")
    void handleNoResourceFound_404() {
        ResponseEntity<ErrorDTO> response =
                handler.handleNoResourceFound(new NoResourceFoundException(HttpMethod.GET, "/phonessss", "phonessss"));

        assertEquals(404, response.getStatusCode().value());

        ErrorDTO body = response.getBody();
        assertNotNull(body);
        assertEquals(404, body.getCode());
        assertEquals("Ruta no encontrada", body.getMessage());
        assertNotNull(body.getTimestamp());
    }

    // ERROR 409 - CONFLICT

    @Test
    @DisplayName("409 - Id repetido")
    void handlePhoneAlreadyExists_devuelve409() {
        ResponseEntity<ErrorDTO> response = handler.handleConflict(new PhoneAlreadyExistsException("SMG-S24U"));

        assertEquals(409, response.getStatusCode().value());

        ErrorDTO body = response.getBody();
        assertNotNull(body);
        assertEquals(409, body.getCode());
        assertEquals("Ya existe un teléfono con id SMG-S24U", body.getMessage());
        assertNotNull(body.getTimestamp());
    }

    // ERROR 500 - INTERNAL SERVER ERROR

    @Test
    @DisplayName("500 - Error no previsto")
    void handleGenericError_500() {
        ResponseEntity<ErrorDTO> response =
                handler.handleGenericError(new RuntimeException("Fallo inesperado de la base de datos"));

        assertEquals(500, response.getStatusCode().value());

        ErrorDTO body = response.getBody();
        assertNotNull(body);
        assertEquals(500, body.getCode());
        assertEquals("Error interno del servidor", body.getMessage());
        assertNotNull(body.getTimestamp());
    }
}
