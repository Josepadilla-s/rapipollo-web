package com.rapipollo.web.controller;

import com.rapipollo.web.model.Galpon;
import com.rapipollo.web.service.GalponService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador web (Spring MVC) encargado de gestionar las
 * solicitudes HTTP relacionadas con el modulo de galpones:
 * listar, crear, editar y eliminar.
 *
 * Sigue el patron MVC: recibe la peticion, delega la logica al
 * servicio {@link GalponService} y selecciona la vista Thymeleaf
 * que debe renderizarse.
 *
 * @author Jose David Padilla Sierra
 */
@Controller
@RequestMapping("/galpones")
public class GalponController {

    private final GalponService galponService;

    @Autowired
    public GalponController(GalponService galponService) {
        this.galponService = galponService;
    }

    /**
     * Muestra el listado de galpones. Si se recibe un parametro
     * de busqueda, filtra los resultados por nombre.
     *
     * GET /galpones
     */
    @GetMapping
    public String listar(@RequestParam(value = "buscar", required = false) String buscar, Model model) {
        model.addAttribute("galpones", galponService.buscarPorNombre(buscar));
        model.addAttribute("buscar", buscar);
        return "galpones/lista";
    }

    /**
     * Muestra el formulario para registrar un nuevo galpon.
     *
     * GET /galpones/nuevo
     */
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("galpon", new Galpon());
        return "galpones/formulario";
    }

    /**
     * Muestra el formulario de edicion precargado con los datos
     * del galpon seleccionado.
     *
     * GET /galpones/editar/{id}
     */
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        Galpon galpon = galponService.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Galpon no encontrado con id: " + id));
        model.addAttribute("galpon", galpon);
        return "galpones/formulario";
    }

    /**
     * Procesa el envio del formulario (tanto para creacion como
     * para edicion, ya que Galpon trae el id cuando se edita).
     * Valida los datos segun las anotaciones de Bean Validation
     * definidas en la entidad {@link Galpon}.
     *
     * POST /galpones/guardar
     */
    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("galpon") Galpon galpon,
                           BindingResult resultado,
                           Model model) {
        if (resultado.hasErrors()) {
            // Si hay errores de validacion, se vuelve a mostrar
            // el formulario con los mensajes correspondientes.
            return "galpones/formulario";
        }
        galponService.guardar(galpon);
        return "redirect:/galpones";
    }

    /**
     * Elimina el galpon con el id indicado y redirige al listado.
     *
     * GET /galpones/eliminar/{id}
     */
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        galponService.eliminar(id);
        return "redirect:/galpones";
    }
}
