package co.com.persona.model.persona.exception;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("ValidationException Tests")
class ValidationExceptionTest {

    @Test
    @DisplayName("Debería crear excepción con lista de errores")
    void deberiaCrearExcepcionConListaDeErrores() {
        List<String> errors = List.of("Error 1", "Error 2", "Error 3");
        ValidationException exception = new ValidationException(errors);

        assertEquals("Error de validación", exception.getMessage());
        assertEquals("VALIDATION_ERROR", exception.getErrorCode());
        assertEquals("Error de validación", exception.getTitle());
        assertEquals(400, exception.getStatusCode());
        assertEquals(errors, exception.getErrors());
        assertEquals(3, exception.getErrors().size());
    }

    @Test
    @DisplayName("Debería crear excepción con lista vacía")
    void deberiaCrearExcepcionConListaVacia() {
        List<String> errors = new ArrayList<>();
        ValidationException exception = new ValidationException(errors);

        assertEquals("Error de validación", exception.getMessage());
        assertEquals(400, exception.getStatusCode());
        assertTrue(exception.getErrors().isEmpty());
    }

    @Test
    @DisplayName("Debería crear excepción con un solo error")
    void deberiaCrearExcepcionConUnSoloError() {
        List<String> errors = List.of("Campo nombre es requerido");
        ValidationException exception = new ValidationException(errors);

        assertEquals(1, exception.getErrors().size());
        assertEquals("Campo nombre es requerido", exception.getErrors().get(0));
    }
}

