/**
 * Sistema de Gestión de Viviendas y Barrios (TP6)
 * Asignatura: Laboratorio de Programación
 * @author Gallardo Dragosetti, Víctor Andrés
 * @version 1.0 (Año 2026)
* * Descripción: Clase de la capa de servicio dedicada a la gestión de los barrios. Se encarga de
 * consultar los barrios guardados y proveer la lista necesaria para llenar el menú desplegable (select)
 * dentro del formulario donde se crean o editan las viviendas.
 */
package com.gallardovictor.tp6.servicio;

import com.gallardovictor.tp6.modelo.Barrio;
import com.gallardovictor.tp6.repository.BarrioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BarrioServicio {

    @Autowired
    private BarrioRepository repository;

    // Metodo para listar los barrios en los formularios web
    public List<Barrio> listarBarrios() { 
        return repository.findAll(); 
    }
}
