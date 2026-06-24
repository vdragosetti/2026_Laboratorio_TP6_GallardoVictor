/**
 * Sistema de Gestión de Viviendas y Barrios (TP6)
 * Asignatura: Laboratorio de Programación
 * * @author Gallardo Dragosetti, Víctor Andrés
 * @version 1.0 (Año 2026)
* * Descripción: Clase entidad que representa una Vivienda en el sistema. Utiliza anotaciones de JPA
 * para mapear sus atributos (calle, nro, titular, habitantes) con las columnas de la tabla correspondiente en MySQL.
 * Incluye la relación ManyToOne para asociar cada vivienda a un barrio especifico mediante su ID.
 */
package com.gallardovictor.tp6.modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "viviendas")
public class Vivienda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 50)
    private String calle;

    private int nro;

    @Column(length = 40)
    private String titular;

    private int habitantes;

    @ManyToOne
    @JoinColumn(name = "barrio_id")
    private Barrio barrio;

    public Vivienda() {}

    public Long getId() { 
        return id; 
    }
    public void setId(Long id) { 
        this.id = id; 
    }
    public String getCalle() { 
        return calle; 
    }
    public void setCalle(String calle) { 
        this.calle = calle; 
    }
    public int getNro() { 
        return nro; 
    }
    public void setNro(int nro) { 
        this.nro = nro; 
    }
    public String getTitular() { 
        return titular; 
    }
    public void setTitular(String titular) { 
        this.titular = titular; 
    }
    public int getHabitantes() { 
        return habitantes; 
    }
    public void setHabitantes(int habitantes) { 
        this.habitantes = habitantes; 
    }
    public Barrio getBarrio() { 
        return barrio; 
    }
    public void setBarrio(Barrio barrio) { 
        this.barrio = barrio; 
    }
}