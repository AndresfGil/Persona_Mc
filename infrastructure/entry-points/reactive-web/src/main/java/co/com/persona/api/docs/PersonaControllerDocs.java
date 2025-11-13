package co.com.persona.api.docs;

import co.com.persona.api.PersonaHandler;
import co.com.persona.api.dto.PersonaRequestDto;
import co.com.persona.api.dto.PersonaResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springdoc.core.annotations.RouterOperation;
import org.springdoc.core.annotations.RouterOperations;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

public interface PersonaControllerDocs {

    @RouterOperations({
            @RouterOperation(
                    path = "/api/persona",
                    produces = MediaType.APPLICATION_JSON_VALUE,
                    method = RequestMethod.POST,
                    beanClass = PersonaHandler.class,
                    beanMethod = "listenGuardarPersona",
                    operation = @Operation(
                            operationId = "createPersona",
                            summary = "Guardar persona",
                            description = "Crea una nueva persona en el sistema",
                            requestBody = @RequestBody(
                                    required = true,
                                    content = @Content(schema = @Schema(implementation = PersonaRequestDto.class))
                            ),
                            responses = {
                                    @ApiResponse(
                                            responseCode = "201",
                                            description = "Persona creada exitosamente",
                                            content = @Content(schema = @Schema(implementation = PersonaResponseDto.class))
                                    ),
                                    @ApiResponse(
                                            responseCode = "400",
                                            description = "Error de validación en los datos enviados"
                                    ),
                                    @ApiResponse(
                                            responseCode = "500",
                                            description = "Error interno del servidor"
                                    )
                            }
                    )
            ),
            @RouterOperation(
                    path = "/api/persona/{id}",
                    produces = MediaType.APPLICATION_JSON_VALUE,
                    method = RequestMethod.GET,
                    beanClass = PersonaHandler.class,
                    beanMethod = "listenObtenerPersonaPorId",
                    operation = @Operation(
                            operationId = "getPersonaById",
                            summary = "Obtener persona por ID",
                            description = "Consulta una persona por su ID de forma reactiva y no bloqueante",
                            responses = {
                                    @ApiResponse(
                                            responseCode = "200",
                                            description = "Persona obtenida exitosamente",
                                            content = @Content(schema = @Schema(implementation = PersonaResponseDto.class))
                                    ),
                                    @ApiResponse(
                                            responseCode = "404",
                                            description = "Persona no encontrada"
                                    ),
                                    @ApiResponse(
                                            responseCode = "400",
                                            description = "ID inválido"
                                    ),
                                    @ApiResponse(
                                            responseCode = "500",
                                            description = "Error interno del servidor"
                                    )
                            }
                    )
            )
    })
    public RouterFunction<ServerResponse> routerFunction(PersonaHandler handler);
}

