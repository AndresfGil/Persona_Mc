package co.com.persona.api;

import co.com.persona.api.dto.PersonaRequestDto;
import co.com.persona.api.helper.DtoValidator;
import co.com.persona.api.helper.PersonaMapper;
import co.com.persona.usecase.persona.PersonaUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class PersonaHandler {

    private final PersonaUseCase personaUseCase;
    private final DtoValidator dtoValidator;
    private final PersonaMapper personaMapper;

    public Mono<ServerResponse> listenGuardarPersona(ServerRequest req) {
        return req.bodyToMono(PersonaRequestDto.class)
                .flatMap(dto -> dtoValidator.validate(dto)
                        .map(personaMapper::toDomain)
                        .flatMap(personaUseCase::savePersona)
                        .map(personaMapper::toResponseDto)
                        .flatMap(responseDto -> ServerResponse
                                .status(HttpStatus.CREATED)
                                .contentType(MediaType.APPLICATION_JSON)
                                .bodyValue(responseDto)));
    }

    public Mono<ServerResponse> listenObtenerPersonaPorId(ServerRequest req) {
        String id = req.pathVariable("id");
        return personaUseCase.getPersonaById(id)
                .map(personaMapper::toResponseDto)
                .flatMap(responseDto -> ServerResponse
                        .status(HttpStatus.OK)
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(responseDto));
    }
}
