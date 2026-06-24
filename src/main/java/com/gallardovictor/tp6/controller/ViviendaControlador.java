/**
 * Sistema de Gestión de Viviendas y Barrios (TP6)
 * Asignatura: Laboratorio de Programación
 * * @author Gallardo Dragosetti, Víctor Andrés
 * @version 1.0 (Año 2026)
* * Descripción: Controlador de la aplicacion basado en el patron MVC (Modelo-Vista-Controlador).
 * Se encarga de recibir las peticiones web del navegador (rutas GET y POST), enviar los datos
 * correspondientes a las páginas HTML de Thymeleaf y comunicarse con la capa de servicio para
 * realizar las operaciones de alta, baja, modificacion y listado (CRUD) de viviendas.
 */
package com.gallardovictor.tp6.controller;

import com.gallardovictor.tp6.modelo.Vivienda;
import com.gallardovictor.tp6.servicio.ViviendaServicio;
import com.gallardovictor.tp6.servicio.BarrioServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/viviendas")
public class ViviendaControlador {

    @Autowired
    private ViviendaServicio viviendaServicio;

    @Autowired
    private BarrioServicio barrioServicio;

    // 1. LISTAR VIVIENDAS
    @GetMapping
    public String listarViviendas(Model modelo) {
        modelo.addAttribute("viviendas", viviendaServicio.listarViviendas());
        return "viviendas"; // Busca el archivo viviendas.html en templates
    }

    // 2. MOSTRAR FORMULARIO DE ALTA
    @GetMapping("/nuevo")
    public String mostrarFormularioCrear(Model modelo) {
        modelo.addAttribute("vivienda", new Vivienda());
        modelo.addAttribute("barrios", barrioServicio.listarBarrios()); // Carga el select de barrios
        return "crear_vivienda";
    }

    // 3. PROCESAR GUARDADO (ALTA Y EDICIÓN)
    @PostMapping
    public String guardarVivienda(@ModelAttribute("vivienda") Vivienda vivienda) {
        viviendaServicio.guardarVivienda(vivienda);
        return "redirect:/viviendas";
    }

    // 4. MOSTRAR FORMULARIO DE EDICIÓN
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model modelo) {
        modelo.addAttribute("vivienda", viviendaServicio.obtenerViviendaPorId(id));
        modelo.addAttribute("barrios", barrioServicio.listarBarrios());
        return "editar_vivienda";
    }

    // 5. ELIMINAR
    @GetMapping("/eliminar/{id}")
    public String eliminarVivienda(@PathVariable Long id) {
        viviendaServicio.eliminarVivienda(id);
        return "redirect:/viviendas";
    }
}