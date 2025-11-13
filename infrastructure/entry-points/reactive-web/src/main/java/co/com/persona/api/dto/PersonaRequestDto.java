package co.com.persona.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "DTO para crear una nueva persona")
public record PersonaRequestDto(

        @Schema(description = "Nombre de la persona", example = "Desarrollo Backend Java", required = true, maxLength = 50)
        @NotBlank(message = "El nombre no puede estar vacío")
        @Size(max = 50, message = "El nombre no puede exceder 50 caracteres")
        String nombre,

        @Schema(description = "Correo de la persona", example = "Creación de la lógica del servidor, APIs y microservicios con Java.", required = true, maxLength = 90)
        @NotBlank(message = "El correo no puede estar vacío")
        @Email(message = "El formato del correo es invalido")
        String correo

) {
}
