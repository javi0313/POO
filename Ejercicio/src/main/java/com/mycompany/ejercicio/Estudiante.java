/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicio;

import java.util.Date;
import java.util.List;

/**
 *
 * @author Estudiante
 */
public abstract class Estudiante extends Persona {
    private  String codigoEstudiante;
    private Direccion direccion;
    private ProgramaAcademico ProgramaAcademico;
    private List<Curso> listaDeCursos;

    public Estudiante(String codigoEstudiante, Direccion direccion, ProgramaAcademico ProgramaAcademico, List<Curso> listaDeCursos, String nombre, String apellido, Date FechaDeNacimiento) {
        super(nombre, apellido, FechaDeNacimiento);
        this.codigoEstudiante = codigoEstudiante;
        this.direccion = direccion;
        this.ProgramaAcademico = ProgramaAcademico;
        this.listaDeCursos = listaDeCursos;
    }

    
    

}
