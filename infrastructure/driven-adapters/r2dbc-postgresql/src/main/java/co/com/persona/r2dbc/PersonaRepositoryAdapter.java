package co.com.persona.r2dbc;

import co.com.persona.model.persona.Persona;
import co.com.persona.model.persona.gateways.PersonaRepository;
import co.com.persona.r2dbc.entities.PersonaEntity;
import co.com.persona.r2dbc.helper.ReactiveAdapterOperations;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public class PersonaRepositoryAdapter extends ReactiveAdapterOperations<
        Persona,
        PersonaEntity,
        Long,
        PersonaReactiveRepository
> implements PersonaRepository {

    public PersonaRepositoryAdapter(PersonaReactiveRepository repository, ObjectMapper mapper) {
        super(repository, mapper, d -> mapper.map(d, Persona.class));
    }

    @Override
    public Mono<Persona> savePersona(Persona persona) {
        return super.save(persona);
    }

    @Override
    public Mono<Persona> getPersonaById(String id) {
        try {
            Long personaId = Long.parseLong(id);
            return super.findById(personaId);
        } catch (NumberFormatException e) {
            return Mono.empty();
        }
    }

    @Override
    public Mono<Persona> getPersonaByCorreo(String correo) {
        return repository.findByCorreo(correo)
                .map(entity -> mapper.map(entity, Persona.class));
    }
}
