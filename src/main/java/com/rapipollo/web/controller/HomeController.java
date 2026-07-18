package com.rapipollo.web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controlador de la pagina de inicio. Redirige automaticamente
 * al listado de galpones, que es el modulo principal de esta
 * evidencia.
 *
 * @author Jose David Padilla Sierra
 */
@Controller
public class HomeController {

    @GetMapping("/")
    public String inicio() {
        return "redirect:/galpones";
    }
}
