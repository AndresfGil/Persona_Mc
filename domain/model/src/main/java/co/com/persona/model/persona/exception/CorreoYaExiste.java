
package co.com.persona.model.persona.exception;

import java.util.List;

public class CorreoYaExiste extends BaseException {

    public CorreoYaExiste(String correo) {
        super(
                "Correo ya registrado",
                "CORREO_EXISTENTE",
                "Correo existente",
                409,
                List.of(("El correo ya se encuentra registrado"))
        );
    }
}

