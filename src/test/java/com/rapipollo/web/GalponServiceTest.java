package com.rapipollo.web;

import com.rapipollo.web.model.Galpon;
import com.rapipollo.web.repository.GalponRepository;
import com.rapipollo.web.service.GalponService;
import com.rapipollo.web.service.GalponServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Pruebas unitarias para {@link GalponServiceImpl}.
 *
 * Se utiliza un repositorio simulado (mock) para aislar la logica
 * de negocio del acceso real a la base de datos.
 *
 * @author Jose David Padilla Sierra
 */
class GalponServiceTest {

    private GalponRepository galponRepository;
    private GalponService galponService;

    @BeforeEach
    void configurar() {
        galponRepository = mock(GalponRepository.class);
        galponService = new GalponServiceImpl(galponRepository);
    }

    @Test
    void debeListarTodosLosGalpones() {
        Galpon g1 = new Galpon("Galpon A", 500, "Zona norte", "ACTIVO");
        Galpon g2 = new Galpon("Galpon B", 300, "Zona sur", "INACTIVO");
        when(galponRepository.findAll()).thenReturn(List.of(g1, g2));

        List<Galpon> resultado = galponService.listarTodos();

        assertEquals(2, resultado.size());
        verify(galponRepository, times(1)).findAll();
    }

    @Test
    void debeGuardarUnGalponNuevoConFechaDeRegistroAutomatica() {
        Galpon nuevo = new Galpon("Galpon C", 400, "Zona este", "ACTIVO");
        nuevo.setFechaRegistro(null);
        when(galponRepository.save(any(Galpon.class))).thenAnswer(inv -> inv.getArgument(0));

        Galpon guardado = galponService.guardar(nuevo);

        assertNotNull(guardado.getFechaRegistro());
        verify(galponRepository, times(1)).save(nuevo);
    }

    @Test
    void debeRetornarVacioSiElGalponNoExiste() {
        when(galponRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Galpon> resultado = galponService.buscarPorId(99L);

        assertTrue(resultado.isEmpty());
    }

    @Test
    void debeEliminarUnGalponPorId() {
        galponService.eliminar(1L);

        verify(galponRepository, times(1)).deleteById(1L);
    }
}
