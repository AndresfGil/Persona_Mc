package co.com.persona.api.helper;

import co.com.persona.api.dto.PersonaRequestDto;
import co.com.persona.api.dto.PersonaResponseDto;
import co.com.persona.model.persona.Persona;
import org.springframework.stereotype.Component;

@Component
public class PersonaMapper {

    public Persona toDomain(PersonaRequestDto dto) {
        return Persona.builder()
                .nombre(dto.nombre())
                .correo(dto.correo())
                .build();
    }

    public PersonaResponseDto toResponseDto(Persona persona) {
        return new PersonaResponseDto(
                persona.getId(),
                persona.getNombre(),
                persona.getCorreo()
        );
    }
}
