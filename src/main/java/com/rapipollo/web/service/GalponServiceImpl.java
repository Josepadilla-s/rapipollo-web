package com.rapipollo.web.service;

import com.rapipollo.web.model.Galpon;
import com.rapipollo.web.repository.GalponRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Implementacion del servicio de negocio {@link GalponService}.
 *
 * Contiene la logica de aplicacion relacionada con los galpones,
 * delegando el acceso a datos al {@link GalponRepository}.
 *
 * @author Jose David Padilla Sierra
 */
@Service
public class GalponServiceImpl implements GalponService {

    private final GalponRepository galponRepository;

    /**
     * Inyeccion de dependencias por constructor (buena practica
     * recomendada frente a la inyeccion por campo con @Autowired).
     *
     * @param galponRepository repositorio de acceso a datos de galpones
     */
    @Autowired
    public GalponServiceImpl(GalponRepository galponRepository) {
        this.galponRepository = galponRepository;
    }

    @Override
    public List<Galpon> listarTodos() {
        return galponRepository.findAll();
    }

    @Override
    public Optional<Galpon> buscarPorId(Long id) {
        return galponRepository.findById(id);
    }

    @Override
    public Galpon guardar(Galpon galpon) {
        // Si el galpon es nuevo (sin id) y no trae fecha de registro,
        // se establece automaticamente la fecha actual.
        if (galpon.getId() == null && galpon.getFechaRegistro() == null) {
            galpon.setFechaRegistro(java.time.LocalDate.now());
        }
        return galponRepository.save(galpon);
    }

    @Override
    public void eliminar(Long id) {
        galponRepository.deleteById(id);
    }

    @Override
    public List<Galpon> buscarPorNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            return listarTodos();
        }
        return galponRepository.findByNombreContainingIgnoreCase(nombre);
    }
}
