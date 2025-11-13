package co.com.persona.model.persona.exception;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("PersonaNoEncontradaException Tests")
class PersonaNoEncontradaExceptionTest {

    @Test
    @DisplayName("Debería crear excepción con mensaje correcto")
    void deberiaCrearExcepcionConMensajeCorrecto() {
        PersonaNoEncontradaException exception = new PersonaNoEncontradaException(null);

        assertEquals("La persona no fue encontrada", exception.getMessage());
        assertEquals("PERSONA_NO_ENCONTRADA", exception.getErrorCode());
        assertEquals("Persona no encontrada", exception.getTitle());
        assertEquals(404, exception.getStatusCode());
        assertNotNull(exception.getErrors());
        assertEquals(1, exception.getErrors().size());
        assertTrue(exception.getErrors().contains("Las persona consultada no ha sido encontrada"));
    }

    @Test
    @DisplayName("Debería crear excepción con lista de IDs")
    void deberiaCrearExcepcionConListaDeIds() {
        List<Long> ids = List.of(1L, 2L, 3L);
        PersonaNoEncontradaException exception = new PersonaNoEncontradaException(ids);

        assertEquals("La persona no fue encontrada", exception.getMessage());
        assertEquals(404, exception.getStatusCode());
    }
}

