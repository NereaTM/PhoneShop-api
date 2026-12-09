package com.nertom.tiendamoviles.apirest.exception;

import com.nertom.tiendamoviles.apirest.dto.ErrorDTO;
import com.nertom.tiendamoviles.domain.exception.*;
import jakarta.validation.ConstraintViolationException;
import java.time.OffsetDateTime;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

/**
 * Convierte las excepciones en respuestas HTTP
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger LOG = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    // ERROR 400 - BAD REQUEST
    // Un parámetro no cumple las reglas del OpenAPI
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorDTO> handleConstraintViolation(final ConstraintViolationException ex) {
        return buildError(HttpStatus.BAD_REQUEST, ex.getMessage());
    }

    // Un parámetro tiene un tipo incorrecto
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorDTO> handleTypeMismatch(final MethodArgumentTypeMismatchException ex) {
        return buildError(HttpStatus.BAD_REQUEST, "Valor no válido para el parámetro " + ex.getName());
    }

    // El cuerpo de la petición no cumple las reglas del OpenAPI
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorDTO> handleBodyValidation(final MethodArgumentNotValidException ex) {
        final FieldError fieldError = ex.getBindingResult().getFieldError();
        if (fieldError == null) {
            return buildError(HttpStatus.BAD_REQUEST, "El cuerpo de la petición no es válido");
        }
        final String motivo =
                "Size".equals(fieldError.getCode()) ? "debe tener al menos 1 elemento" : fieldError.getDefaultMessage();
        return buildError(HttpStatus.BAD_REQUEST, fieldError.getField() + ": " + motivo);
    }

    // La marca no está en el catálogo de marcas o está desactivada
    @ExceptionHandler({BrandNotFoundException.class, BrandInactiveException.class})
    public ResponseEntity<ErrorDTO> handleBadRequest(final RuntimeException ex) {
        return buildError(HttpStatus.BAD_REQUEST, ex.getMessage());
    }

    // ERROR 404 - NOT FOUND
    // No se encuentra el teléfono, su almacenamiento, su color o el pedido
    @ExceptionHandler({
        PhoneNotFoundException.class,
        StorageOptionNotFoundException.class,
        ColorOptionNotFoundException.class,
        OrderNotFoundException.class
    })
    public ResponseEntity<ErrorDTO> handleNotFound(final RuntimeException ex) {
        return buildError(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    // La ruta no existe
    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ErrorDTO> handleNoResourceFound(final NoResourceFoundException ex) {
        return buildError(HttpStatus.NOT_FOUND, "Ruta no encontrada");
    }

    // ERROR 409
    // Id duplicado, marca repetida o pedido que no está en pendiente de pago
    @ExceptionHandler({
        PhoneAlreadyExistsException.class,
        BrandAlreadyExistsException.class,
        InvalidOrderStatusException.class
    })
    public ResponseEntity<ErrorDTO> handleConflict(final RuntimeException ex) {
        return buildError(HttpStatus.CONFLICT, ex.getMessage());
    }

    // ERROR 500 - INTERNAL SERVER ERROR
    // Cualquier error no previsto
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDTO> handleGenericError(final Exception ex) {
        LOG.error("Error no controlado", ex);
        return buildError(HttpStatus.INTERNAL_SERVER_ERROR, "Error interno del servidor");
    }

    private ResponseEntity<ErrorDTO> buildError(final HttpStatus status, final String message) {
        final ErrorDTO error =
                new ErrorDTO().code(status.value()).message(message).timestamp(OffsetDateTime.now());
        return ResponseEntity.status(status).body(error);
    }
}
