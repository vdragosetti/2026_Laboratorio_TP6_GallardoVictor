/**
 * Sistema de Gestión de Viviendas y Barrios (TP6)
 * Asignatura: Laboratorio de Programación
 * @author Gallardo Dragosetti, Víctor Andrés
 * @version 1.0 (Año 2026)
* * Descripción: Interfaz que actua como repositorio para la entidad Vivienda. Al heredar de
 * JpaRepository, permite conectarse con la base de datos MySQL y usar de manera automatica operaciones
 * como buscar, guardar y eliminar registros a través de Spring Data JPA, sin necesidad de escribir codigo SQL a mano.
 */
package com.gallardovictor.tp6.repository;

import com.gallardovictor.tp6.modelo.Vivienda;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ViviendaRepository extends JpaRepository<Vivienda, Long> {
}