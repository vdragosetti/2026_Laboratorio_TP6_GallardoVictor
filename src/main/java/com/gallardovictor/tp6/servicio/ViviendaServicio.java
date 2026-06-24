/**
 * Sistema de Gestión de Viviendas y Barrios (TP6)
 * Asignatura: Laboratorio de Programación
 * @author Gallardo Dragosetti, Víctor Andrés
 * @version 1.0 (Año 2026)
* * Descripción: Clase de la capa de servicio que centraliza la lógica de negocio para las viviendas.
 * Funciona como un puente intermedio entre el controlador web y el repositorio de datos, asegurando
 * que el manejo de la información esté separado de la interfaz gráfica.
 */
package com.gallardovictor.tp6.servicio;

import com.gallardovictor.tp6.modelo.Vivienda;
import com.gallardovictor.tp6.repository.ViviendaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ViviendaServicio {

    @Autowired
    private ViviendaRepository viviendaRepository;

    public List<Vivienda> listarViviendas() {
        return viviendaRepository.findAll();
    }

    public void guardarVivienda(Vivienda vivienda) {
        viviendaRepository.save(vivienda);
    }

    public void eliminarVivienda(Long id) {
        viviendaRepository.deleteById(id);
    }

    public Vivienda obtenerViviendaPorId(Long id) {
        return viviendaRepository.findById(id).orElse(null);
    }
}