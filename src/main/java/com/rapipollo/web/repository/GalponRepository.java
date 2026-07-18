package com.rapipollo.web.repository;

import com.rapipollo.web.model.Galpon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio de acceso a datos para la entidad {@link Galpon}.
 *
 * Al extender de JpaRepository, Spring Data JPA genera automaticamente
 * la implementacion de las operaciones CRUD basicas (guardar, buscar
 * por id, listar todos, eliminar, etc.), evitando escribir SQL o
 * codigo JDBC manual para estas operaciones.
 *
 * @author Jose David Padilla Sierra
 */
@Repository
public interface GalponRepository extends JpaRepository<Galpon, Long> {

    /**
     * Busca todos los galpones que se encuentren en un estado
     * operativo especifico (por ejemplo, "ACTIVO").
     *
     * Spring Data JPA construye la consulta automaticamente a
     * partir del nombre del metodo.
     *
     * @param estado estado operativo a filtrar
     * @return lista de galpones que coinciden con el estado dado
     */
    List<Galpon> findByEstadoIgnoreCase(String estado);

    /**
     * Busca galpones cuyo nombre contenga el texto indicado,
     * sin distinguir mayusculas/minusculas. Utilizado por el
     * buscador del modulo web.
     *
     * @param nombre texto a buscar dentro del nombre del galpon
     * @return lista de galpones coincidentes
     */
    List<Galpon> findByNombreContainingIgnoreCase(String nombre);
}
