package co.com.persona.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "DTO para la respuesta de una persona")
public record PersonaResponseDto(

        @Schema(description = "ID único de la persona generado por el sistema", example = "1")
        Long id,

        @Schema(description = "Nombre de la persona", example = "Juan alvarez")
        String nombre,

        @Schema(description = "Correo de la persona", example = "ejemplo@gmail.com")
        String correo
) {
}
