/**
 * Sistema de Gestión de Viviendas y Barrios (TP6)
 * Asignatura: Laboratorio de Programación
 * * @author Gallardo Dragosetti, Víctor Andrés
 * @version 1.0 (Año 2026)
* * Descripción: Clase entidad que representa un Barrio en el sistema. Mapea la estructura de la tabla
 * de barrios en MySQL y sirve como entidad de referencia (clave primaria) para la asignacion de las viviendas.
 */

package com.gallardovictor.tp6.modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "barrios")
public class Barrio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 30)
    private String nombre;

    public Barrio() {}

    public Barrio(Long id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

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
}