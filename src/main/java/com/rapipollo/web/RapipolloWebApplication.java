package com.rapipollo.web;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal del modulo web de RAPIPOLLO.
 *
 * Este proyecto corresponde a la evidencia GA7-220501096-AA3-EV01
 * (Codificacion de modulos del software stand-alone, web y movil),
 * y expone mediante una aplicacion web el modulo de gestion de
 * galpones avicolas, construido sobre el framework Spring Boot
 * (Spring MVC + Spring Data JPA + Thymeleaf).
 *
 * @author Jose David Padilla Sierra
 */
@SpringBootApplication
public class RapipolloWebApplication {

    /**
     * Punto de entrada de la aplicacion. Arranca el contenedor
     * embebido de Spring Boot (Tomcat) y expone el modulo web
     * en el puerto configurado en application.properties.
     *
     * @param args argumentos de linea de comandos (no se usan)
     */
    public static void main(String[] args) {
        SpringApplication.run(RapipolloWebApplication.class, args);
    }
}
