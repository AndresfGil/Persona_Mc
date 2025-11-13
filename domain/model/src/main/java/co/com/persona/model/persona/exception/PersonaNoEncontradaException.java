package co.com.persona.model.persona.exception;

import java.util.List;

public class PersonaNoEncontradaException extends BaseException {

    public PersonaNoEncontradaException(List<Long> idsNoEncontrados) {
        super(
                "La persona no fue encontrada",
                "PERSONA_NO_ENCONTRADA",
                "Persona no encontrada",
                404,
                List.of(("Las persona consultada no ha sido encontrada"))
        );
    }
}

