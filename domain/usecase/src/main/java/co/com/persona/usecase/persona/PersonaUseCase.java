package co.com.persona.usecase.persona;

import co.com.persona.model.persona.Persona;
import co.com.persona.model.persona.exception.CorreoYaExiste;
import co.com.persona.model.persona.exception.PersonaNoEncontradaException;
import co.com.persona.model.persona.gateways.PersonaRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class PersonaUseCase {

    private final PersonaRepository personaRepository;

    public Mono<Persona> savePersona(Persona persona){
        return personaRepository.getPersonaByCorreo(persona.getCorreo())
                .flatMap(existente -> Mono.<Persona>error(new CorreoYaExiste(persona.getCorreo())))
                .switchIfEmpty(personaRepository.savePersona(persona));
    }

    public Mono<Persona> getPersonaById(String id){
        return personaRepository.getPersonaById(id)
                .switchIfEmpty(Mono.error(new PersonaNoEncontradaException(null)));
    }
}
