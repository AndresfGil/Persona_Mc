package co.com.persona.model.persona.exception;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("CorreoYaExiste Tests")
class CorreoYaExisteTest {

    @Test
    @DisplayName("Debería crear excepción con mensaje correcto")
    void deberiaCrearExcepcionConMensajeCorrecto() {
        String correo = "test@example.com";
        CorreoYaExiste exception = new CorreoYaExiste(correo);

        assertEquals("Correo ya registrado", exception.getMessage());
        assertEquals("CORREO_EXISTENTE", exception.getErrorCode());
        assertEquals("Correo existente", exception.getTitle());
        assertEquals(409, exception.getStatusCode());
        assertNotNull(exception.getErrors());
        assertEquals(1, exception.getErrors().size());
        assertTrue(exception.getErrors().contains("El correo ya se encuentra registrado"));
    }

    @Test
    @DisplayName("Debería crear excepción con diferentes correos")
    void deberiaCrearExcepcionConDiferentesCorreos() {
        CorreoYaExiste exception1 = new CorreoYaExiste("correo1@test.com");
        CorreoYaExiste exception2 = new CorreoYaExiste("correo2@test.com");

        assertEquals("Correo ya registrado", exception1.getMessage());
        assertEquals("Correo ya registrado", exception2.getMessage());
        assertEquals(409, exception1.getStatusCode());
        assertEquals(409, exception2.getStatusCode());
    }
}

