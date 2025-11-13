package co.com.persona.model.persona.exception;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("BaseException Tests")
class BaseExceptionTest {

    @Test
    @DisplayName("Debería crear excepción con todos los campos correctamente")
    void deberiaCrearExcepcionConTodosLosCampos() {
        String mensaje = "Mensaje de error";
        String errorCode = "ERROR_CODE";
        String title = "Título del error";
        int statusCode = 400;
        List<String> errors = List.of("Error 1", "Error 2");

        BaseException exception = new BaseException(mensaje, errorCode, title, statusCode, errors) {};

        assertEquals(mensaje, exception.getMessage());
        assertEquals(errorCode, exception.getErrorCode());
        assertEquals(title, exception.getTitle());
        assertEquals(statusCode, exception.getStatusCode());
        assertEquals(errors, exception.getErrors());
        assertNotNull(exception.getTimestamp());
        assertTrue(exception.getTimestamp().isBefore(LocalDateTime.now().plusSeconds(1)));
    }

    @Test
    @DisplayName("Debería tener timestamp al momento de creación")
    void deberiaTenerTimestampAlMomentoDeCreacion() {
        LocalDateTime antes = LocalDateTime.now();
        BaseException exception = new BaseException("Mensaje", "CODE", "Title", 400, List.of()) {};
        LocalDateTime despues = LocalDateTime.now();

        assertTrue(exception.getTimestamp().isAfter(antes.minusSeconds(1)));
        assertTrue(exception.getTimestamp().isBefore(despues.plusSeconds(1)));
    }

    @Test
    @DisplayName("Debería permitir lista de errores nula")
    void deberiaPermitirListaDeErroresNula() {
        BaseException exception = new BaseException("Mensaje", "CODE", "Title", 400, null) {};

        assertNull(exception.getErrors());
    }
}

