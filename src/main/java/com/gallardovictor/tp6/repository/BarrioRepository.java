/**
 * Sistema de Gestión de Viviendas y Barrios (TP6)
 * Asignatura: Laboratorio de Programación
 * @author Gallardo Dragosetti, Víctor Andrés
 * @version 1.0 (Año 2026)
* * Descripción: Interfaz que actua como repositorio para la entidad Barrio. Proporciona el acceso directo
 * a la tabla de barrios en MySQL para obtener la informacion de soporte requerida por el sistema de viviendas.
 */
package com.gallardovictor.tp6.repository;

import com.gallardovictor.tp6.modelo.Barrio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BarrioRepository extends JpaRepository<Barrio, Long> {
}
