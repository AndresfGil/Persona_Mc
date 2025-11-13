package co.com.persona.r2dbc;

import co.com.persona.r2dbc.entities.PersonaEntity;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface PersonaReactiveRepository extends ReactiveCrudRepository<PersonaEntity, Long>, ReactiveQueryByExampleExecutor<PersonaEntity> {

    Mono<PersonaEntity> findByCorreo(String correo);
}
