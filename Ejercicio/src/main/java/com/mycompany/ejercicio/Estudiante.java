/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicio;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 *
 * @author Estudiante
 */
public abstract class Estudiante extends Persona {
    private  String codigoEstudiante ;
    private Direccion direccion;
    private ProgramaAcademico ProgramaAcademico;
    private List<Curso> cursosMatriculados;
    
    public Estudiante() {
        super();
        this.codigoEstudiante = "EST" + codigoEstudiante;
        this.direccion = new Direccion();
        this.ProgramaAcademico = ProgramaAcademico;
        this.cursosMatriculados = new ArrayList<>();
    }

    public Estudiante(String codigoEstudiante, Direccion direccion, ProgramaAcademico Program, List<Curso> listaDeCursos, String n1, String apellido, Date FechaDeNacimiento, String calle, String pais, String ciudad) {
        super(n1, apellido, FechaDeNacimiento); 
        this.codigoEstudiante = "EST" + codigoEstudiante;
        this.direccion = new Direccion(calle, ciudad, pais);
        this.ProgramaAcademico = Program;
        this.cursosMatriculados = listaDeCursos;
    }

    public String getCodigoEstudiante() {
        return codigoEstudiante;
    }

    public void setCodigoEstudiante(String codigoEstudiante) {
        this.codigoEstudiante = codigoEstudiante;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    public ProgramaAcademico getProgramaAcademico() {
        return ProgramaAcademico;
    }

    public void setProgramaAcademico(ProgramaAcademico ProgramaAcademico) {
        this.ProgramaAcademico = ProgramaAcademico;
    }

    public List<Curso> getListaDeCursos() {
        return cursosMatriculados;
    }

    public void setListaDeCursos(List<Curso> listaDeCursos) {
        this.cursosMatriculados = listaDeCursos;
    }

    
    

}
