package co.com.persona.model.persona;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Persona Tests")
class PersonaTest {

    @Test
    @DisplayName("Debería crear persona con builder")
    void deberiaCrearPersonaConBuilder() {
        Persona persona = Persona.builder()
                .id(1L)
                .nombre("Juan Pérez")
                .correo("juan@example.com")
                .build();

        assertEquals(1L, persona.getId());
        assertEquals("Juan Pérez", persona.getNombre());
        assertEquals("juan@example.com", persona.getCorreo());
    }

    @Test
    @DisplayName("Debería crear persona con constructor vacío")
    void deberiaCrearPersonaConConstructorVacio() {
        Persona persona = new Persona();

        assertNull(persona.getId());
        assertNull(persona.getNombre());
        assertNull(persona.getCorreo());
    }

    @Test
    @DisplayName("Debería crear persona con constructor completo")
    void deberiaCrearPersonaConConstructorCompleto() {
        Persona persona = new Persona(1L, "Juan Pérez", "juan@example.com");

        assertEquals(1L, persona.getId());
        assertEquals("Juan Pérez", persona.getNombre());
        assertEquals("juan@example.com", persona.getCorreo());
    }

    @Test
    @DisplayName("Debería modificar persona con setters")
    void deberiaModificarPersonaConSetters() {
        Persona persona = new Persona();
        persona.setId(1L);
        persona.setNombre("Juan Pérez");
        persona.setCorreo("juan@example.com");

        assertEquals(1L, persona.getId());
        assertEquals("Juan Pérez", persona.getNombre());
        assertEquals("juan@example.com", persona.getCorreo());
    }

    @Test
    @DisplayName("Debería crear copia con toBuilder")
    void deberiaCrearCopiaConToBuilder() {
        Persona personaOriginal = Persona.builder()
                .id(1L)
                .nombre("Juan Pérez")
                .correo("juan@example.com")
                .build();

        Persona personaModificada = personaOriginal.toBuilder()
                .nombre("Pedro García")
                .build();

        assertEquals(1L, personaModificada.getId());
        assertEquals("Pedro García", personaModificada.getNombre());
        assertEquals("juan@example.com", personaModificada.getCorreo());
        assertEquals("Juan Pérez", personaOriginal.getNombre());
    }
}

