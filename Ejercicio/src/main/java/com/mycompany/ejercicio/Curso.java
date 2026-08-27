/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicio;

import java.util.List;

/**
 *
 * @author Estudiante
 */
public class Curso {
    private int idCurso;
    private String nombre;
    private List<Estudiante> Estudiante;

    public Curso() {
    }

    public int getIdPrograma() {
        return idCurso;
    }

    public void setIdPrograma(int idPrograma) {
        this.idCurso = idPrograma;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Estudiante> getEstudiante() {
        return Estudiante;
    }

    public void setEstudiante(List<Estudiante> Estudiante) {
        this.Estudiante = Estudiante;
    }

    public Curso(int idCurso, String nombre, List<Estudiante> Estudiante) {
        this.idCurso = idCurso;
        this.nombre = nombre;
        this.Estudiante = Estudiante;
    }
}
