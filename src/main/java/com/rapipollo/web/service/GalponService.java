package com.rapipollo.web.service;

import com.rapipollo.web.model.Galpon;

import java.util.List;
import java.util.Optional;

/**
 * Contrato del servicio de negocio para la gestion de galpones.
 *
 * Separar la interfaz de su implementacion permite desacoplar
 * el controlador de la logica concreta de persistencia y facilita
 * pruebas unitarias mediante mocks.
 *
 * @author Jose David Padilla Sierra
 */
public interface GalponService {

    /** Retorna todos los galpones registrados. */
    List<Galpon> listarTodos();

    /** Busca un galpon por su identificador. */
    Optional<Galpon> buscarPorId(Long id);

    /** Guarda un galpon nuevo o actualiza uno existente. */
    Galpon guardar(Galpon galpon);

    /** Elimina un galpon por su identificador. */
    void eliminar(Long id);

    /** Filtra los galpones cuyo nombre contenga el texto indicado. */
    List<Galpon> buscarPorNombre(String nombre);
}
