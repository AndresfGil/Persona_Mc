package co.com.persona.usecase.persona;

import co.com.persona.model.persona.Persona;
import co.com.persona.model.persona.exception.CorreoYaExiste;
import co.com.persona.model.persona.exception.PersonaNoEncontradaException;
import co.com.persona.model.persona.gateways.PersonaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("PersonaUseCase Tests")
class PersonaUseCaseTest {

    @Mock
    private PersonaRepository personaRepository;

    @InjectMocks
    private PersonaUseCase personaUseCase;

    private Persona persona;
    private Persona personaGuardada;

    @BeforeEach
    void setUp() {
        persona = Persona.builder()
                .nombre("Juan Pérez")
                .correo("juan@example.com")
                .build();

        personaGuardada = Persona.builder()
                .id(1L)
                .nombre("Juan Pérez")
                .correo("juan@example.com")
                .build();
    }

    @Test
    @DisplayName("Debería guardar persona cuando el correo no existe")
    void deberiaGuardarPersonaCuandoCorreoNoExiste() {
        when(personaRepository.getPersonaByCorreo(anyString()))
                .thenReturn(Mono.empty());
        when(personaRepository.savePersona(any(Persona.class)))
                .thenReturn(Mono.just(personaGuardada));

        StepVerifier.create(personaUseCase.savePersona(persona))
                .expectNext(personaGuardada)
                .verifyComplete();
    }


    @Test
    @DisplayName("Debería obtener persona por ID cuando existe")
    void deberiaObtenerPersonaPorIdCuandoExiste() {
        when(personaRepository.getPersonaById("1"))
                .thenReturn(Mono.just(personaGuardada));

        StepVerifier.create(personaUseCase.getPersonaById("1"))
                .expectNext(personaGuardada)
                .verifyComplete();
    }

    @Test
    @DisplayName("Debería lanzar PersonaNoEncontradaException cuando la persona no existe")
    void deberiaLanzarPersonaNoEncontradaExceptionCuandoNoExiste() {
        when(personaRepository.getPersonaById("999"))
                .thenReturn(Mono.empty());

        StepVerifier.create(personaUseCase.getPersonaById("999"))
                .expectErrorMatches(throwable ->
                        throwable instanceof PersonaNoEncontradaException &&
                        throwable.getMessage().equals("La persona no fue encontrada")
                )
                .verify();
    }

    @Test
    @DisplayName("Debería manejar correo vacío correctamente")
    void deberiaManejarCorreoVacioCorrectamente() {
        Persona personaSinCorreo = Persona.builder()
                .nombre("Sin Correo")
                .correo("")
                .build();

        when(personaRepository.getPersonaByCorreo(""))
                .thenReturn(Mono.empty());
        when(personaRepository.savePersona(any(Persona.class)))
                .thenReturn(Mono.just(personaSinCorreo));

        StepVerifier.create(personaUseCase.savePersona(personaSinCorreo))
                .expectNext(personaSinCorreo)
                .verifyComplete();
    }
}

