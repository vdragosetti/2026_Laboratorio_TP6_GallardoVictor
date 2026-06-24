/**
 * Sistema de Gestión de Viviendas y Barrios (TP6)
 * Asignatura: Laboratorio de Programación
 * @author Gallardo Dragosetti, Víctor Andrés
 * @version 1.0 (Año 2026)
* * Descripción: Clase principal que arranca el proyecto. Contiene la anotación @SpringBootApplication,
 * la cual activa la autoconfiguracion del framework e inicia el servidor interno Tomcat para que la
 * aplicacion web funcione localmente.
 */
package com.gallardovictor.tp6;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}