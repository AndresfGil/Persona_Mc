package co.com.persona.model.persona.gateways;

import co.com.persona.model.persona.Persona;
import reactor.core.publisher.Mono;

public interface PersonaRepository {

    Mono<Persona> savePersona(Persona persona);

    Mono<Persona> getPersonaById(String id);

    Mono<Persona> getPersonaByCorreo(String correo);
}
