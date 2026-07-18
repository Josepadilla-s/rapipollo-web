package com.rapipollo.web.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

/**
 * Entidad que representa un galpon avicola dentro del sistema
 * RAPIPOLLO. Cada galpon almacena la informacion basica requerida
 * para su administracion dentro de la granja.
 *
 * Esta clase es mapeada por JPA/Hibernate a la tabla "galpones".
 *
 * @author Jose David Padilla Sierra
 */
@Entity
@Table(name = "galpones")
public class Galpon {

    /** Identificador unico del galpon (llave primaria autoincremental). */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Nombre o codigo identificador del galpon. Campo obligatorio. */
    @NotBlank(message = "El nombre del galpon es obligatorio")
    @Size(max = 100, message = "El nombre no puede superar los 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nombre;

    /** Capacidad maxima de aves que puede alojar el galpon. */
    @NotNull(message = "La capacidad es obligatoria")
    @Positive(message = "La capacidad debe ser un numero positivo")
    @Column(nullable = false)
    private Integer capacidad;

    /** Ubicacion fisica del galpon dentro de la granja. */
    @NotBlank(message = "La ubicacion es obligatoria")
    @Size(max = 150)
    @Column(nullable = false, length = 150)
    private String ubicacion;

    /** Estado operativo del galpon (ej: ACTIVO, INACTIVO, MANTENIMIENTO). */
    @NotBlank(message = "El estado es obligatorio")
    @Column(nullable = false, length = 30)
    private String estado;

    /** Fecha en que el galpon fue registrado en el sistema. */
    @Column(name = "fecha_registro", nullable = false)
    private LocalDate fechaRegistro;

    /**
     * Constructor vacio requerido por JPA.
     */
    public Galpon() {
    }

    /**
     * Constructor de conveniencia para crear un galpon nuevo
     * (sin id, ya que lo asigna la base de datos) con la fecha
     * de registro establecida automaticamente al dia actual.
     */
    public Galpon(String nombre, Integer capacidad, String ubicacion, String estado) {
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.ubicacion = ubicacion;
        this.estado = estado;
        this.fechaRegistro = LocalDate.now();
    }

    // ---------------------------------------------------------
    // Getters y setters
    // ---------------------------------------------------------

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(Integer capacidad) {
        this.capacidad = capacidad;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
}
