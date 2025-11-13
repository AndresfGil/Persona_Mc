package co.com.persona.api;

import co.com.persona.api.docs.PersonaControllerDocs;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.GET;
import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class RouterRest implements PersonaControllerDocs {

    @Bean
    @Override
    public RouterFunction<ServerResponse> routerFunction(PersonaHandler handler) {
        return route(POST("/api/persona"), handler::listenGuardarPersona)
                .andRoute(GET("/api/persona/{id}"), handler::listenObtenerPersonaPorId);
    }
}
